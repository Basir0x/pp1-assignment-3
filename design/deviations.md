# Avvikelser från designen i del A

Klassdiagrammet över koden ligger i `../uml/class-diagram.mmd` med bild i
`../uml/class-diagram.png`. Här är det som blev annorlunda mot `uml/design.mmd`.

## Det som lades till

- `RoomAction` i `scene`. I del A realiserade varje åtgärd `Action` direkt, och alla sju hade samma
  kod för att hålla reda på rummet och hämta enheterna. Jag bröt ut det i en abstrakt klass som har
  rummet och `targets(Home)`, så att varje åtgärd bara skriver sin egen `instanceof`-prövning.
- `Device.state()`, en abstrakt metod där varje enhet beskriver sitt eget läge. `describe()` ligger
  kvar i `Device` och bygger texten `namn (rum): läge`.
- `Percent` i `device`, eftersom ljusstyrka och batterinivå har samma regel: 0 till 100.
- `Home.LOW_BATTERY_PERCENT`, så att `Main` kan skriva ut samma gräns som `Home` filtrerar på.
- `Home.devicesById`, en `Map<String, Device>` med id som nyckel. Det är den som gör att id:n måste
  vara unika och att `findById` blir ett uppslag.
- `Scene.getName()`, för att `Main` ska kunna skriva ut scenariots namn.
- `SwitchOn`. Del A hade bara `SwitchOff`, men "Morgon" tänder i köket.
- `Main` finns med i klassdiagrammet över koden, eftersom den är med i sekvensdiagrammet.

## Persiennen

`Openable`, `Blind` och `OpenAll` lades till i en commit som bara lägger till filer. Ingen befintlig
klass ändrades, vilket var vad jag trodde i del A. `Scene` har en lista med `Action`, `Action` frågar
`Home` efter `Device` och prövar förmågor, och `Home` lagrar `Device`. Den enda ändringen var i
`Main`, i en egen commit efteråt.

## Det som inte ändrades

- `Action.apply` har kvar signaturen `int apply(Home)` och returnerar antalet påverkade enheter.
- Det finns ingen `UnlockAll`. Inget scenario i kravtexten låser upp, och behövs det är det bara en ny
  åtgärdsklass.
- `Dimmable` ärver `Switchable`, för en dimbar lampa kan alltid tändas och släckas.
