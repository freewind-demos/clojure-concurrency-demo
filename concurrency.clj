;; Clojure 并发原语演示

;; Atom - 原子引用
(println "=== Atom (原子引用) ===")
(def counter (atom 0))
(println "初始值:" @counter)

;; 使用 swap! 更新
(swap! counter inc)
(println "swap! 后:" @counter)

;; 使用 reset! 重置
(reset! counter 100)
(println "reset! 后:" @counter)

;; 使用 add-watch 监听变化
(def watched-counter (atom 0))
(add-watch watched-counter :log
  (fn [key ref old new]
    (println "变化:" key old "->" new)))
(swap! watched-counter inc)
(swap! watched-counter + 10)

;; Ref - 软件事务内存 (STM)
(println "\n=== Ref (软件事务内存) ===")
(def account-a (ref 1000))
(def account-b (ref 2000))

(println "初始账户A:" @account-a)
(println "初始账户B:" @account-b)

;; 事务中修改多个 ref
(dosync
  (alter account-a - 500)
  (alter account-b + 500))

(println "转账后账户A:" @account-a)
(println "转账后账户B:" @account-b)

;; Agent - 异步代理
(println "\n=== Agent (异步代理) ===")
(def logger (agent []))

;; 异步发送消息
(send logger conj "消息1")
(send logger conj "消息2")
(send logger conj "消息3")

;; 等待代理完成
(await logger)
(println "日志:" @logger)

;; 使用 await-for 设置超时
(send logger conj "消息4")
(await-for 1000 logger)
(println "更多日志:" @logger)

;; Atom 线程安全示例
(println "\n=== 线程安全计数器 ===")
(def thread-safe-counter (atom 0 :validator #(>= % 0)))

;; 模拟多线程竞争
(defn increment-n-times [n]
  (dotimes [_ n]
    (swap! thread-safe-counter inc)))

;; 使用 future 并发执行
(println "初始值:" @thread-safe-counter)
(future (increment-n-times 1000))
(future (increment-n-times 1000))
(Thread/sleep 100)
(println "并发增加后:" @thread-safe-counter)

;; Promise 和 Delay
(println "\n=== Promise 和 Delay ===")

;; Delay - 延迟计算
(def delayed (delay (+ 1 2)))
(println "delay 未触发:" (realized? delayed))
(println "delay 已触发:" @delayed)
(println "delay 后:" (realized? delayed))

;; Promise - 单次交付
(def p (promise))
(future (deliver p "计算结果"))
(println "Promise 结果:" @p)

;; Future - 异步计算
(println "\n=== Future (异步计算) ===")
(def f (future (+ 1 2 3 4 5)))
(println "Future 结果:" @f)

;; 带超时的 future
(println "Future with timeout:" (deref (future (Thread/sleep 100) :done) 50 :timeout))

(println "\n并发原语演示完成!")
