// Ghidra script - Find JNI/decompression functions in libnesec.so
import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.DecompInterface;
import ghidra.app.decompiler.DecompileResults;
import ghidra.program.model.listing.Function;
import ghidra.program.model.listing.FunctionManager;
import ghidra.program.model.symbol.Reference;
import ghidra.program.model.listing.Instruction;
import ghidra.program.model.listing.CodeUnit;
import ghidra.util.task.ConsoleTaskMonitor;
import java.util.*;

public class NisFindJNI extends GhidraScript {

    @Override
    public void run() throws Exception {
        FunctionManager fm = currentProgram.getFunctionManager();
        DecompInterface decomp = new DecompInterface();
        decomp.openProgram(currentProgram);
        ConsoleTaskMonitor monitor = new ConsoleTaskMonitor();

        // 收集所有被调用函数
        Map<String, Set<String>> funcCalls = new HashMap<>();
        Map<String, Long> funcAddrs = new HashMap<>();

        for (Function func : fm.getFunctions(true)) {
            String name = func.getName();
            long addr = func.getEntryPoint().getOffset();
            funcAddrs.put(name, addr);

            // 解析汇编找调用
            Set<String> calls = new HashSet<>();
            try {
                var body = func.getBody();
                if (body != null) {
                    var listing = currentProgram.getListing();
                    var insns = listing.getInstructions(body, true);
                    while (insns.hasNext()) {
                        Instruction insn = insns.next();
                        Reference[] refs = getReferencesFrom(insn.getAddress());
                        for (Reference ref : refs) {
                            Function target = fm.getFunctionContaining(ref.getToAddress());
                            if (target != null) {
                                calls.add(target.getName());
                            }
                        }
                    }
                }
            } catch (Exception e) {}
            funcCalls.put(name, calls);
        }

        // 1. 列出所有调用 fopen/fread/mmap 的函数（文件读取，可能读取 DEX）
        println("=== 文件操作相关函数 ===");
        for (Map.Entry<String, Set<String>> e : funcCalls.entrySet()) {
            for (String call : e.getValue()) {
                if (call.equals("fopen") || call.equals("fread") || call.equals("mmap")
                    || call.equals("open") || call.equals("read")) {
                    long addr = funcAddrs.get(e.getKey());
                    println(String.format("  %s @ 0x%x calls: %s", e.getKey(), addr, e.getValue()));
                    break;
                }
            }
        }

        // 2. 列出调用 inflate (zlib) 的函数
        println("\n=== zlib/inflate 相关函数 ===");
        for (Map.Entry<String, Set<String>> e : funcCalls.entrySet()) {
            for (String call : e.getValue()) {
                if (call.toLowerCase().contains("inflate") || call.toLowerCase().contains("uncompress")) {
                    long addr = funcAddrs.get(e.getKey());
                    println(String.format("  %s @ 0x%x calls: %s", e.getKey(), addr, e.getValue()));
                    break;
                }
            }
        }

        // 3. 列出最大的函数（可能包含复杂解密逻辑）
        println("\n=== 最大的 15 个函数 ===");
        List<Function> sortedFuncs = new ArrayList<>();
        for (Function f : fm.getFunctions(true)) {
            sortedFuncs.add(f);
        }
        sortedFuncs.sort((a, b) -> Long.compare(b.getBody().getNumAddresses(), a.getBody().getNumAddresses()));
        for (int i = 0; i < Math.min(15, sortedFuncs.size()); i++) {
            Function f = sortedFuncs.get(i);
            println(String.format("  %s @ 0x%x size=%d", f.getName(), f.getEntryPoint().getOffset(), f.getBody().getNumAddresses()));
        }

        // 4. 尝试反编译最大的前 5 个函数
        println("\n=== 最大函数反编译（前 5 个）===");
        for (int i = 0; i < Math.min(5, sortedFuncs.size()); i++) {
            Function f = sortedFuncs.get(i);
            println(String.format("\n--- %s @ 0x%x (size=%d) ---", f.getName(), f.getEntryPoint().getOffset(), f.getBody().getNumAddresses()));
            try {
                DecompileResults result = decomp.decompileFunction(f, 60, monitor);
                if (result.decompileCompleted()) {
                    String code = result.getDecompiledFunction().getC();
                    // 只打印前 40 行
                    String[] lines = code.split("\n");
                    for (int j = 0; j < Math.min(40, lines.length); j++) {
                        println("  " + lines[j]);
                    }
                }
            } catch (Exception ex) {
                println("  反编译失败: " + ex.getMessage());
            }
        }

        decomp.closeProgram();
        println("\n分析完成");
    }
}
