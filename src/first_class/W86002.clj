(ns first-class.W86002)

(defn eql [a b]
  (= a b))

(defn prod-of-evens [l]
  (reduce * 1 (filter even? l)))

(defn my-reverse [l]
  (reverse l))

(defn scalar-product [a b]
  (reduce + 0 (map * a b)))

(defn count-in [lists x]
  (map (fn [lst] (count (filter (partial = x) lst))) lists))

(defn first-word [s]
  (apply str (take-while #(not= % \space) (drop-while #(= % \space) s))))

