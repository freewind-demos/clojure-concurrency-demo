# Clojure 并发原语演示

## 启动和使用

```bash
clj -M concurrency.clj
```

## 代码说明

### Atom
```clojure
(def counter (atom 0))
(swap! counter inc)
(reset! counter 100)
```
- 无事务的原子更新
- 适合独立状态

### Ref
```clojure
(dosync
  (alter account-a - 500)
  (alter account-b + 500))
```
- 软件事务内存 (STM)
- 保证多个 ref 的一致性

### Agent
```clojure
(send logger conj "消息")
```
- 异步消息队列
- 适合日志、缓存等

### Future
```clojure
(future (+ 1 2))
```
- 异步执行代码块

### Promise
```clojure
(def p (promise))
(deliver p "结果")
```
- 单次交付机制

### Delay
- 延迟计算

## 简介

Clojure 提供了丰富的并发原语，包括 Atom、Ref、Agent、Future 等，可以轻松处理各种并发场景。
