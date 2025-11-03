(ns intro.S96390)

(defn my-count1 [l]
  (if (empty? l)
    0
    (inc (my-count1 (rest l)))))

(defn my-count2 [l]
  (loop [lst l i 0]
    (if (empty? lst)
      i
      (recur (rest lst) (inc i)))))

(defn my-maximum1 [l]
  (if (empty? (rest l))
    (first l)
    (max (first l) (my-maximum1 (rest l)))))

(defn my-maximum2 [l]
  (loop [lst l m (first l)]
    (if (empty? lst)
      m
      (recur (rest lst) (max m (first lst))))))

(defn average1 [ll]
  (letfn [(aux [l sum count]
         (if (empty? l)
           (/ sum count)
           (aux (rest l) (+ sum (first l)) (inc count))))] 
  (aux ll 0 0)))



(defn average2 [ll]
  (loop [l ll sum 0 count 0]
    (if (empty? l)
      (/ sum count)
      (recur (rest l) (+ sum (first l)) (inc count)))))