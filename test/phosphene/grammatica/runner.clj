(ns phosphene.grammatica.runner
  (:require [clojure.test :refer [run-tests]]
            [phosphene.grammatica.core-test]
            [phosphene.grammatica.mg.core-test]
            [phosphene.grammatica.mg.derivation-tree-test]
            [phosphene.grammatica.mg.machine-test]
            [phosphene.grammatica.brzozowski-test]
            [phosphene.grammatica.compiler-test]))

(defn -main [& _args]
  (println "Running phosphene/grammatica test suite (unit + spec + MG + DerivationTree + Machine + Brzozowski + Compiler)...")
  (let [summary (run-tests 'phosphene.grammatica.core-test
                           'phosphene.grammatica.mg.core-test
                           'phosphene.grammatica.mg.derivation-tree-test
                           'phosphene.grammatica.mg.machine-test
                           'phosphene.grammatica.brzozowski-test
                           'phosphene.grammatica.compiler-test)]
    (if (and (zero? (:fail summary)) (zero? (:error summary)))
      (do
        (println "All grammatica Clojure tests and spec validations passed cleanly!")
        (System/exit 0))
      (do
        (println "Test failures encountered:" summary)
        (System/exit 1)))))
