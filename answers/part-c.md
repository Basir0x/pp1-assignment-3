# Del C: AI-jämförelse

## Prompten

Verktyg: **Grok (xAI), senaste modellen**. Jag bad om en design i Java med klasser, gränssnitt och
motivering, och klistrade in kravtexten från `REQUIREMENTS.md`:

```
Du är javautvecklare och ska hjälpa mig designa ett program. Läs kravtexten och föreslå en design i
Java: vilka klasser och gränssnitt som behövs, vilka metoder de viktigaste ska ha, och en kort
motivering till varför du väljer den designen. Skriv klasserna i paketen capability, device, home och
scene. Kravtexten:

Familjen Lindqvist har köpt ett hus med tre rum och kök och vill styra det från ett program.
I varje rum finns lampor. Vissa lampor kan bara tändas och släckas, andra kan också dimmas till en
viss ljusstyrka i procent. I vardagsrummet och sovrummet sitter termostater där man ställer in den
temperatur man vill ha, någonstans mellan 5 och 30 grader. Ytterdörren och altandörren har smarta lås
som kan låsas och låsas upp. I hallen sitter en rörelsesensor: när den är aktiverad märker den om
någon rör sig där. I köket sitter ett smart vägguttag som kaffebryggaren är kopplad till, och uttaget
kan slås på och av precis som en lampa.
Låsen och rörelsesensorn går på batteri. Vi vill kunna se hur mycket batteri de har kvar, och få en
lista över de enheter som har mindre än 20 procent kvar.
Varje enhet har ett namn som vi väljer själva och sitter i ett rum. Två lampor kan heta likadant om de
sitter i olika rum, så systemet måste kunna skilja dem åt på något annat sätt.
Det viktigaste är scenarier. Med ett enda kommando ska många enheter ändras samtidigt. "Godnatt" ska
släcka alla lampor, stänga av kaffebryggaren, låsa alla dörrar, sänka värmen till 18 grader och
aktivera rörelsesensorn. "Filmkväll" ska dimma lamporna i vardagsrummet till 20 procent och släcka i
köket. Vi vill själva kunna sätta ihop nya scenarier. Ett scenario ska bara påverka de enheter där det
är meningsfullt: att dimma ett lås går inte, och då ska ingenting hända.
Nästa år tänker vi skaffa smarta persienner, och det ska gå att lägga till nya sorters enheter utan
att det som redan fungerar behöver skrivas om.
```

Hela svaret ligger i `ai-design.md`.

## Jämförelse

| Skillnad | Min design | AI:ns design | Vilken är bättre, och varför? |
|---|---|---|---|
| Vad en körning ger tillbaka | `Action.apply(Home)` returnerar `int` och `Scene.run(Home)` summerar, så `Main` kan skriva ut "Godnatt påverkade 10 enheter" | `SceneAction.execute(House)` är `void` och `Scene.activate(House)` är `void`, så inget scenario räknar enheter | Min. Kravet säger att en körning ska returnera hur många enheter som påverkades, och det talet går inte att få ut ur AI:ns design. |
| Enhetens läge som text | `Device.describe()` är `final` och bygger `namn (rum): läge` av den abstrakta `state()`, som varje enhet skriver själv | `Device` har bara `getId`, `getName` och `getRoomName`; ingen metod lämnar läget, och enhetsklasserna visas bara som `{ ... }` | Min. Kravet är att kunna se vad enheterna har för läge. I AI:ns design måste den som skriver ut läget känna igen varje klass, så en ny enhetstyp kräver ändring i utskriften (**Open/closed**). |
| Vem som bestämmer id:t | Id:t skickas in när enheten skapas (`new Lamp("hall-tak", …)`) och `Home.addDevice` kastar `IllegalArgumentException` om id:t redan finns | `Device` skapar sitt eget `UUID.randomUUID()` i konstruktorn, och enheter läggs i `Room.addDevice` i stället för i huset | Min. `House` ser aldrig när en enhet läggs till och kan därför inte hålla id:n unika, fast det är hemmet som har den regeln. AI:n ger `Device` två ansvar, att vara enhet och att dela ut identitet (**Single responsibility**). |
| Lamporna och arvet | `DimmableLamp extends Lamp`, så den ärver tända och släcka och lägger bara till `setBrightness` | `DimmableLight extends Device implements Dimmable`, alltså inte `Light`; `turnOn` och `turnOff` skrivs i både `Light` och `DimmableLight` | Min. AI:ns design har samma kod på två ställen, och en dimbar lampa är ingen `Light` där, så det finns ingen gemensam typ för "lampa". Hos mig är den ändå `Switchable`, eftersom `Dimmable` ärver `Switchable`. |
| Uppslag efter förmåga | `RoomAction.targets(Home)` ger rätt enheter, sedan `instanceof` i varje åtgärd, alltså sju nästan likadana loopar | `<T> List<T> House.findDevices(Class<T> capability)` med strömmar, och `findDevicesInRoom(roomName, klass)` för ett rum | AI:ns. En generisk fråga i stället för sju loopar blir kortare och lättare att bygga vidare på, och den håller `scene` fri från enhetsklasser precis som min lösning. Här är AI:ns design bättre. |

Båda designerna använder smala gränssnitt som scenarierna frågar efter, och det är den viktigaste
likheten. Skillnaden är vad som ligger runt omkring: AI:n bygger scenarierna med en builder och låter
enheten bestämma sitt eget id, medan jag har scenarierna som egna objekt och låter hemmet hålla id:n
unika.

## Svårast och tid

Svårast var att hålla scenarierna helt fria från konkreta enhetsklasser, särskilt Godnatt som rör fyra
olika förmågor samtidigt, och att bestämma var valideringen ska ligga. Jag kom vidare genom att spela
igenom Godnatt i klassdiagrammet innan jag skrev någon kod, och sedan bygga en enhet, en åtgärd och ett
test i taget. När persiennen gick att lägga till med bara nya filer visste jag att designen höll.

Ungefärlig tid: del A 2 timmar, del B 7 timmar, del C 1 timme.
