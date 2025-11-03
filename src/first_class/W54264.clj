(ns first-class.W54264)

(defn my-map [f coll]
  (for [x coll](f x)))

(defn my-filter [f coll]
  (for [x coll :when (f x)] x))

(defn my-zip-with [f coll1 coll2]
  (for [[a b] (map vector coll1 coll2)] (f a b)))

(defn thingify [coll1 coll2]
  (for [a coll1 b coll2 :when (zero? (mod a b))] [a b]))

(defn factors [n]
  (for [x (range 1 (inc n)) :when (zero? (mod n x))] x))