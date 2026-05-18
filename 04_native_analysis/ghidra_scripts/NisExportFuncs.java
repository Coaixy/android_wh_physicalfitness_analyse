import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.DecompInterface;
import ghidra.app.decompiler.DecompileResults;
import ghidra.program.model.listing.*;
import ghidra.program.model.symbol.*;
import ghidra.util.task.ConsoleTaskMonitor;
import java.util.*;

public class NisExportFuncs extends GhidraScript {
    @Override
    public void run() throws Exception {
        FunctionManager fm = currentProgram.getFunctionManager();
        DecompInterface decomp = new DecompInterface();
        decomp.openProgram(currentProgram);
        ConsoleTaskMonitor monitor = new ConsoleTaskMonitor();
        
        // 查找外部符号表（虽然有加密的名称，但 PLT stubs 是明确的）
        println("=== PLT Stubs (外部函数调用) ===");
        for (Function func : fm.getFunctions(true)) {
            String name = func.getName();
            // 打印部分 PLT 函数 (它们以特定方式命名)
            if (name.contains("::") || name.startsWith("_")) {
                println(String.format("  %s @ 0x%x", name, func.getEntryPoint().getOffset()));
            }
        }
        
        // 对最大的函数进行完整反编译
        List<Function> sortedFuncs = new ArrayList<>();
        for (Function f : fm.getFunctions(true)) {
            sortedFuncs.add(f);
        }
        sortedFuncs.sort((a, b) -> Long.compare(b.getBody().getNumAddresses(), a.getBody().getNumAddresses()));
        
        println("\n=== 最大 3 个函数完整反编译 ===");
        for (int i = 0; i < Math.min(3, sortedFuncs.size()); i++) {
            Function f = sortedFuncs.get(i);
            println(String.format("\n--- [FUNC %d] %s @ 0x%x (size=%d) ---", 
                i, f.getName(), f.getEntryPoint().getOffset(), f.getBody().getNumAddresses()));
            try {
                DecompileResults result = decomp.decompileFunction(f, 120, monitor);
                if (result.decompileCompleted()) {
                    String code = result.getDecompiledFunction().getC();
                    println(code);
                } else {
                    println("反编译未完成");
                }
            } catch (Exception ex) {
                println("反编译失败: " + ex.getMessage());
            }
        }
        
        decomp.closeProgram();
    }
}
