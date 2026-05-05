# Mandelbrot Generator

Genererer et billede af Mandelbrot-sættet i Java.

> Erstat `WIDTH` og `HEIGHT` med de ønskede pixelværdier, f.eks. `800 600`.

---

## Kompilér programmet

Stå i projektmappen og kør:

```bash
javac -d out src/main/java/sample/*.java
```

---

## Kør programmet

### Sekventiel version
```bash
java -cp out sample.Main WIDTH HEIGHT
```

### Parallel version
```bash
java -cp out sample.Main --parallel WIDTH HEIGHT
```

---

## Benchmark med Hyperfine

> **Krav:** [hyperfine] skal være installeret, og du skal befinde dig i projektmappen.

### Sekventiel version
```bash
hyperfine 'java -cp out sample.Main --benchmark WIDTH HEIGHT'
```

### Parallel version
```bash
hyperfine 'java -cp out sample.Main --benchmark --parallel WIDTH HEIGHT'
```
