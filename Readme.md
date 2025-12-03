# 🚀 TaskEngine

A lightweight, educational Java project that builds a **custom thread pool** and **blocking queue** from scratch using **core Java concurrency** (`synchronized`, `wait()`, `notify()`).

---

## ✨ Features

* 🧵 **Fixed worker thread pool**
* 📥 **Custom blocking queue** (circular buffer + wait/notify)
* 🚦 **Rejection policies:**

  * `BLOCK`
  * `REJECT`
  * `CALLER_RUNS`
  * `TIMED_WAIT`
* 📊 **Metrics tracking:**

  * submitted / completed / failed
  * active workers
  * execution time
* 🛑 **Graceful shutdown**

---

## 📦 Components

* `Task` → functional interface
* `SimpleBlockingQueue` → core Java blocking queue
* `TaskEngine` → thread pool + metrics + policies
* `RejectionPolicy` → behavior when queue is full
* `TaskEngineStats` → metrics snapshot

---

## 🧠 Concepts Learned

* Thread lifecycle
* Intrinsic locks (`synchronized`)
* Condition waiting using `wait()` & `notify()`
* Producer–consumer pattern
* Backpressure
* Atomic counters
* Circular buffer queues
* Thread pool internals

---

## 🧪 Quick Example

```java
TaskEngine engine = new TaskEngine(
    4,                      // worker threads
    10,                     // queue capacity
    RejectionPolicy.BLOCK,  // policy
    0                       // timeout for TIMED_WAIT
);

engine.submit(() -> System.out.println("Hello TaskEngine!"));
```

---

## 🛣 Roadmap

* ⛔ `shutdownNow()` implementation
* ⏱ Delayed & periodic tasks
* 🥇 Task priorities
* ⚙️ Custom ThreadFactory
* 🔍 More advanced metrics
