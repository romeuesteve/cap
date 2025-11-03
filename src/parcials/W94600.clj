(ns parcials.W94600)

(defn until1 [p f v]
  (loop [val v]
    (if (p val)
      val
      (recur (f val)))))

(defn until2 [p f v]
  (first (drop-while #(not (p %)) (iterate f v))))

(defn mcd [x y]
  (first (until1
   (fn [[a b]] (= a b))
   (fn [[a b]]
     (cond
       (> a b) [(- a b) b]
       (< a b) [a (- b a)]
       (= a b) [a b]))
   [x y])))
