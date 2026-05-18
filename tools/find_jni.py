# Ghidra headless script - 查找 JNI 入口和解密函数
# 用法: analyzeHeadless <project> <name> -import <so> -postScript find_jni.py

from ghidra.app.decompiler import DecompInterface
from ghidra.util.task import ConsoleTaskMonitor

monitor = ConsoleTaskMonitor()
decomp = DecompInterface()
decomp.openProgram(currentProgram)

fm = currentProgram.getFunctionManager()
funcs = list(fm.getFunctions(True))

print("=" * 60)
print("JNI 入口分析 - libnesec.so")
print("=" * 60)

# 1. 列出所有函数
print(f"\n总共找到 {len(funcs)} 个函数")

# 2. 查找调用 RegisterNatives 的函数（JNI_OnLoad 的特征）
print("\n--- 查找 RegisterNatives 调用 ---")
for func in funcs:
    func_name = func.getName()
    # 检查是否是外部函数引用
    if 'JNI' in func_name.upper() or 'RegisterNatives' in func_name:
        print(f"  找到 JNI 相关: {func_name} @ 0x{func.getEntryPoint().getOffset():x}")

# 3. 查找调用 fopen/fread/mmap 的函数（文件读取）
print("\n--- 查找文件操作函数 ---")
file_ops = ['fopen', 'fread', 'fseek', 'mmap', 'open']
for func in funcs:
    func_name = func.getName().lower()
    for op in file_ops:
        if op in func_name:
            print(f"  文件操作: {func.getName()} @ 0x{func.getEntryPoint().getOffset():x}")

# 4. 查找调用 zlib inflate 的函数
print("\n--- 查找 zlib/压缩函数 ---")
for func in funcs:
    func_name = func.getName().lower()
    if any(s in func_name for s in ['inflate', 'deflate', 'compress', 'uncompress', 'zlib']):
        print(f"  压缩相关: {func.getName()} @ 0x{func.getEntryPoint().getOffset():x}")

# 5. 对入口点函数尝试反编译
print("\n--- 反编译前 10 个函数 ---")
count = 0
for func in funcs:
    if count >= 10:
        break
    result = decomp.decompileFunction(func, 30, monitor)
    if result.decompileCompleted():
        func_name = func.getName()
        print(f"\n  [{func_name} @ 0x{func.getEntryPoint().getOffset():x}]")
        code = result.getDecompiledFunction().getC()
        # 只打印前 20 行
        lines = code.split('\n')[:20]
        for line in lines:
            print(f"    {line}")
    count += 1

# 6. 查找所有调用了 fopen 的函数
print("\n--- 调用 fopen 的函数 ---")
for func in funcs:
    # Check for calls to fopen
    called_funcs = set()
    body = func.getBody()
    if body is None:
        continue
    listing = currentProgram.getListing()
    insns = listing.getInstructions(body, True)
    for insn in insns:
        refs = getReferencesFrom(insn.getAddress())
        for ref in refs:
            to_addr = ref.getToAddress()
            refed_func = fm.getFunctionContaining(to_addr)
            if refed_func:
                called_funcs.add(refed_func.getName())
    if any('fopen' in c or 'open' == c or 'fread' in c or 'mmap' == c for c in called_funcs):
        print(f"  {func.getName()} @ 0x{func.getEntryPoint().getOffset():x} calls: {sorted(called_funcs)}")

decomp.closeProgram()
print("\n分析完成")
