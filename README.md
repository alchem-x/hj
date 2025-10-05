# HJ - Java 25 HTTP服务器

一个简单的HTTP服务器，使用Java 25最新特性开发，带有现代化的Swing界面。

## 🚀 快速开始

只需要一行命令即可运行：

```bash
java HJ.java
```

## ✨ 特性

- **🔥 Java 25隐式类**：无需显式类定义，使用最新的Java语法
- **🌐 HTTP服务器**：基于jdk.httpserver模块，提供/hi端点
- **🖥️ 现代化UI**：Swing界面，带有状态指示和控制按钮
- **🎯 完美居中**：使用GridBagLayout实现水平和垂直居中
- **🟢🔴 状态指示**：使用emoji显示服务器运行状态

## 📋 使用说明

1. **启动程序**：
   ```bash
   java HJ.java
   ```

2. **控制服务器**：
   - 点击"Start Server"按钮启动HTTP服务器
   - 点击"Stop Server"按钮停止服务器
   - 状态指示灯会实时显示服务器状态

3. **访问服务**：
   服务器启动后，可以通过浏览器访问：
   ```
   http://localhost:8080/hi
   ```

## 🏗️ 代码架构

```
HJ.java (隐式类文件)
├── void main() - 程序入口
├── static class HttpServerController - 服务器控制逻辑
└── static class ServerUI - UI界面逻辑
```

## 🔧 技术特点

- **Java 25隐式类**：`void main()`直接作为程序入口
- **静态内部类**：逻辑清晰的代码组织
- **依赖注入**：UI控制器通过构造函数注入
- **面向对象**：实例方法而非静态方法
- **代码风格统一**：所有实例方法调用使用`this.method()`形式

## 📱 界面说明

- **🟢 绿色指示灯**：服务器运行中
- **🔴 红色指示灯**：服务器已停止
- **状态文本**：显示当前服务器状态和端口信息
- **居中显示**：文本块完美水平和垂直居中

## 📝 开发说明

本项目展示了Java 25的最新特性，包括：
- 隐式类（Implicit Classes）
- 现代Swing UI开发
- HTTP服务器开发
- 清晰的代码架构设计

## 🔗 相关链接

- [Java 25官方文档](https://docs.oracle.com/en/java/javase/25/)
- [Claude Code](https://claude.com/claude-code) - 本项目的AI助手

---

🤖 使用Claude Code生成 | Generated with [Claude Code](https://claude.com/claude-code)