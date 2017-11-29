# Design Circular Queue in Java

Implement a bounded FIFO queue with a fixed-size integer array. The head marks the oldest element, and the write index marks the next insertion slot. Each index wraps to zero after the last slot. The element count distinguishes a full queue from an empty one even when both indices coincide, so every slot is usable.

With capacity three, enqueue 10, 20, and 30. Enqueuing 40 fails while the queue is full. Dequeue 10, then enqueue 40 into the freed slot at index zero. The front is now 20 and the rear is 40.

## Operations and Big O complexity

| Operation | Behavior | Worst-case time |
| --- | --- | --- |
| enQueue(value) | Append a value, returning false if full | O(1) |
| deQueue() | Remove the oldest value, returning false if empty | O(1) |
| Front(), Rear() | Read the oldest or newest value, returning -1 if empty | O(1) |
| isEmpty(), isFull() | Check the element count | O(1) |

Construction takes O(k) time and O(k) space for a positive capacity k. Each subsequent operation uses O(1) additional space. All integer values can be stored. Use isEmpty() to distinguish an empty queue from a stored -1.

## Run

```sh
javac MyCircularQueue.java
java MyCircularQueue
```

Expected output

```text
false
20
40
```
