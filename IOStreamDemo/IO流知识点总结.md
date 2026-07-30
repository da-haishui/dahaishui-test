# Java IO流 完整知识点总结

## 目录

- [IO流体系分类](#io流体系分类)
- [节点流（直接操作文件）](#节点流直接操作文件)
- [处理流（包装增强）](#处理流包装增强)
- [其他重要知识点](#其他重要知识点)
- [NIO与传统IO对比](#nio与传统io对比)
- [最佳实践](#最佳实践)

---

## IO流体系分类

### 按流向分
| 类型 | 基类 | 作用 |
|------|------|------|
| 输入流 | `InputStream` / `Reader` | 读取数据 → 程序 |
| 输出流 | `OutputStream` / `Writer` | 程序 → 写入数据 |

### 按数据类型分
| 类型 | 适用场景 | 单位 | 基类 |
|------|----------|------|------|
| 字节流 | 二进制文件（图片、视频、音频） | 8位字节 | `InputStream` / `OutputStream` |
| 字符流 | 文本文件 | 16位字符 | `Reader` / `Writer` |

### 按功能分
| 类型 | 作用 |
|------|------|
| 节点流 | 直接连接数据源/目的地（文件、字节数组等） |
| 处理流 | 包装节点流，提供增强功能（缓冲、转换、数据类型支持等） |

---

## 节点流（直接操作文件）

### ✅ 已在案例中覆盖

| 类 | 类型 | 作用 | 案例位置 |
|----|------|------|----------|
| `FileInputStream` | 字节输入 | 从文件读取字节 | Case4_CopyImage.java, FileBackupDemo.java |
| `FileOutputStream` | 字节输出 | 写字节到文件 | Case4_CopyImage.java, FileBackupDemo.java |
| `FileReader` | 字符输入 | 从文件读取字符 | Case2_ReadFirstFile.java |
| `FileWriter` | 字符输出 | 写字符到文件 | Case1_WriteFirstFile.java |

### ➕ 补充节点流

| 类 | 类型 | 作用 | 补充案例位置 |
|----|------|------|--------------|
| `ByteArrayInputStream` | 字节输入 | 从内存字节数组读取 | SupplementDemo.java → byteArrayStreamDemo |
| `ByteArrayOutputStream` | 字节输出 | 写入内存字节数组 | SupplementDemo.java → byteArrayStreamDemo |
| `StringReader` | 字符输入 | 从字符串读取字符 | SupplementDemo.java → stringStreamDemo |
| `StringWriter` | 字符输出 | 写入字符串缓冲区 | SupplementDemo.java → stringStreamDemo |

---

## 处理流（包装增强）

### ✅ 已在案例中覆盖

| 类 | 作用 | 应用场景 | 案例位置 |
|----|------|----------|----------|
| `BufferedInputStream` | 缓冲字节输入，提高性能 | 减少IO次数，大文件读写 | FileBackupDemo.java |
| `BufferedOutputStream` | 缓冲字节输出，提高性能 | 减少IO次数，大文件读写 | FileBackupDemo.java |
| `BufferedReader` | 缓冲字符输入 | `readLine()` 按行读取 | Case3_BufferedReadWrite.java, Case9_KeyboardToFile.java |
| `BufferedWriter` | 缓冲字符输出 | `newLine()` 写入换行 | Case3_BufferedReadWrite.java, Case9_KeyboardToFile.java |
| `InputStreamReader` | 转换流：字节输入 → 字符输入 | 指定编码，解决中文乱码 | Case8_EncodingSolution.java, Case9_KeyboardToFile.java |
| `OutputStreamWriter` | 转换流：字符输出 → 字节输出 | 指定编码，解决中文乱码 | Case8_EncodingSolution.java |
| `DataInputStream` | 直接读写基本数据类型 | `readInt()` `readDouble()` 等 | Case6_ReadWriteDataTypes.java |
| `DataOutputStream` | 直接写入基本数据类型 | `writeInt()` `writeDouble()` 等 | Case6_ReadWriteDataTypes.java |
| `ObjectInputStream` | 对象反序列化 | 从文件恢复Java对象 | Case7_ObjectSerialization.java |
| `ObjectOutputStream` | 对象序列化 | 将Java对象写入文件 | Case7_ObjectSerialization.java |
| `PrintStream` | 打印流 | 方便打印各种数据类型 | （System.out就是PrintStream） |
| `PrintWriter` | 字符打印流 | 方便打印，自动换行 | IOStreamDemo1.java → printStreamDemo |

### ➕ 补充处理流

| 类 | 作用 | 应用场景 | 补充案例位置 |
|----|------|----------|--------------|
| `PushbackReader` | 推回输入流 | 可将读取的字符推回流，用于语法解析 | IOStreamDemo1.java → pushbackDemo |
| `SequenceInputStream` | 序列流 | 合并多个输入流顺序读取 | SupplementDemo.java → sequenceInputStreamDemo |
| `GZIPOutputStream` | GZIP压缩 | 压缩数据减小体积 | SupplementDemo.java → gzipCompressDemo |
| `GZIPInputStream` | GZIP解压 | 读取压缩数据 | SupplementDemo.java → gzipCompressDemo |
| `ZipOutputStream` / `ZipInputStream` | ZIP压缩包 | 处理ZIP压缩文件，支持多个文件 | - |
| `PipedInputStream` / `PipedOutputStream` | 管道流 | 线程间通信 | - |

---

## RandomAccessFile（随机访问文件）

特点：
- 不属于字节流/字符流体系，独立类
- 支持随机读写，可以移动文件指针到任意位置
- 既可以读又可以写

**应用场景：**
- 断点续传
- 大文件分块下载
- 修改文件特定位置而不用重写整个文件

**案例位置：** `SupplementDemo.java → randomAccessFileDemo`

---

## File类（文件抽象）

✅ **已覆盖知识点：**
- `exists()` 判断文件是否存在
- `createNewFile()` 创建新文件
- `getName()` / `getAbsolutePath()` 获取文件名/路径
- `length()` 获取文件大小
- `isFile()` / `isDirectory()` 判断类型
- `canRead()` / `canWrite()` 权限判断
- `delete()` / `deleteOnExit()` 删除文件
- `mkdir()` / `mkdirs()` 创建目录

➕ **补充：递归遍历目录**
`SupplementDemo.java → fileRecursionDemo`

---

## 对象序列化要点

✅ **已覆盖：**
- 必须实现 `Serializable` 接口才能序列化
- `serialVersionUID` 序列化版本ID，用于版本兼容
- `transient` 关键字修饰的字段不会被序列化

➕ **补充要点：**
1. 静态变量不会被序列化（静态变量属于类，不属于对象）
2. 父类序列化了，子类自动可序列化
3. 子类序列化，父类没实现Serializable：
   - 父类的字段不会被序列化
   - 反序列化时父类需要无参构造
4. 集合类已经实现了Serializable，可以直接序列化整个ArrayList

---

## 编码问题

✅ **已覆盖：**
- 转换流 `InputStreamReader`/`OutputStreamWriter` 可以指定编码
- 不同编码读取会导致中文乱码
- 推荐使用 `UTF-8`

➕ **常见编码对比：**
| 编码 | 中文占字节 | 说明 |
|------|-----------|------|
| ASCII | - | 只能表示英文字母数字 |
| ISO-8859-1 | 1字节 | 单字节编码，中文会乱码 |
| GBK/GB2312 | 2字节 | 中文国标编码 |
| UTF-8 | 中文3字节 | 国际通用，兼容ASCII，推荐使用 |
| UTF-16 | 2字节 | Java内存中char使用UTF-16 |

---

## NIO相关（JDK7+ NIO.2）

✅ **已覆盖：**
- `Path` / `Paths` 路径表示
- `Files.write()` 一键写入
- `Files.readAllLines()` 读取所有行
- `Files.copy()` / `Files.move()` / `Files.deleteIfExists()` 文件操作
- `Files.createDirectory()` 创建目录
- `Files.walk()` / `Files.walkFileTree()` 遍历目录

➕ **补充NIO知识点：**
- `FileChannel` 文件通道
  - `transferTo` / `transferFrom` 零拷贝复制
  - 大文件复制性能优于传统IO
  - 案例位置：`SupplementDemo.java → fileChannelDemo`

---

## IO vs NIO 对比

| IO | NIO |
|----|-----|
| 面向流 | 面向缓冲区 |
| 阻塞IO | 非阻塞IO（可选择） |
| 无选择器 | 有选择器（Selector） |
| 单个字节/字符操作 | 缓冲区批量操作 |

**适用场景：**
- 传统IO：简单文件操作、小数据量读写，代码简单
- NIO：高并发网络服务器、大文件处理，性能更好

---

## 常见问题与坑

### 1. **资源关闭问题**
❌ 错误：不关闭流，导致资源泄漏，文件句柄耗尽
✅ 正确：使用 `try-with-resources` 自动关闭（所有案例都演示了）

### 2. **字节流字符流混用问题**
❌ 错误：用字节流读文本，然后强转char，中文乱码
❌ 错误：用字符流读二进制文件，会损坏数据
✅ 正确：二进制文件用字节流，文本文件用字符流

### 3. **读写一个字节时，read()返回int的原因**
- `read()` 返回 `-1` 表示读到末尾
- `byte` 范围是 -128~127，`-1` 是有效值，会冲突
- 所以返回 `int`，正常范围 0~255，`-1` 表示结束

### 4. **`write(byte[] b, int off, int len)` 参数含义**
- `b`：字节数组
- `off`：从数组哪个位置开始
- `len`：写入多少个字节
- ✅ 必须写 `len` 不能写 `b.length`，因为最后一次读取不一定填满整个数组

### 5. **`new FileWriter(file)` vs `new FileWriter(file, true)`**
- 第二个参数 `append`：`true` 追加，`false` 覆盖（默认false）

### 6. **为什么缓冲流更快？**
- 传统IO：每次 `read()` 都要调用系统调用，切换内核态，开销大
- 缓冲流：先一次性读满缓冲区，用户程序从缓冲区取，减少系统调用次数

---

## 文件复制的几种方式对比

| 方式 | 代码特点 | 性能 | 推荐 |
|------|----------|------|------|
| 一次一个字节 | 简单，每次读一个字节 | 很慢 | 不推荐 |
| 字节数组缓冲 | `byte[] buffer = new byte[1024]`，批量读写 | 快 | ✅ 推荐 |
| 缓冲流包装 | `BufferedInputStream` + `BufferedOutputStream` | 更快 | ✅✓ 推荐 |
| `FileChannel.transferTo` | NIO零拷贝 | 最快（大文件） | 大文件推荐 |
| `Files.copy` | 一行代码 | JDK内部优化 | 简单场景推荐 |

**标准复制模板（推荐）：**
```java
try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(src));
     BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dest))) {
    byte[] buffer = new byte[1024];
    int len;
    while ((len = bis.read(buffer)) != -1) {
        bos.write(buffer, 0, len);
    }
}
```

---

## 最佳实践

1. **总是使用 `try-with-resources`** 自动关闭流，避免资源泄漏
2. **根据场景选择正确的流：**
   - 二进制文件（图片、视频）→ 字节流
   - 文本文件 → 字符流
   - 需要按行处理 → `BufferedReader`
3. **总是用缓冲流包装节点流**，性能提升明显
4. **涉及中文必须指定编码**，不要依赖平台默认编码
5. **大文件复制** 使用缓冲字节数组或NIO FileChannel
6. **小文件读写** 使用 `Files.readAllLines()` / `Files.write()` 代码更简洁
