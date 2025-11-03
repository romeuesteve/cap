(ns parcials.Y98441)

(defn vector-especial? [v]
  (empty? (drop-while 
  (fn [[a b]]
    (cond
      (and (odd? a) (even? b)) true
      (and (even? a) (odd? b)) true
      :else false))
  (partition 2 1 v))))