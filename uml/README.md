# UML

| Fil | Innehåll |
|---|---|
| `design.mmd` | Klassdiagram från del A (Mermaid, källan) |
| `design.png` | Exporterad bild av `design.mmd` |
| `class-diagram.mmd`, `class-diagram.png` | Klassdiagram över den färdiga koden (del B) |
| `sequence-goodnight.mmd`, `sequence-goodnight.png` | Sekvensdiagram för Godnatt (del B) |

## Rita om bilden

Diagrammet är skrivet i Mermaid och kan redigeras som text. Öppna `design.mmd` i IntelliJ (plugin
"Mermaid") eller på <https://mermaid.live> och exportera till PNG, eller kör:

```
npx -y @mermaid-js/mermaid-cli -i uml/design.mmd -o uml/design.png -b white -w 2000
```

Bilden i arkivet är renderad med vit bakgrund. Ändrar du `.mmd` ska `.png` ritas om, så att de två
filerna visar samma sak.

## Notation

- `Device <|-- Lamp` — arv (generalisering), heldragen linje med öppen triangel.
- `Switchable <|.. Lamp` — realisering av gränssnitt, streckad linje med öppen triangel.
- `Home "1" o-- "0..*" Device` — aggregation, öppen romb vid helheten, multiplicitet i båda ändar.
- `Scene "1" *-- "1..*" Action` — komposition, fylld romb vid helheten.
- `Scene ..> Home` — beroende, streckad linje med öppen pil.
