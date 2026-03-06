## Lancer le projet

```bash
chmod +x run.sh
./run.sh
```

Ou manuellement :
```bash
find src -name "*.java" | xargs javac -d target/classes
java -cp target/classes com.atelier.prototype.ui.MainUI
```
