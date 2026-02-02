# Administrativt System för Webbshop

Ett skolprojekt som syftar till att öva objektorienterad programmering i Java, med fokus på arv, polymorfism och listor.

## Syfte
- Skapa ett administrativt system för en webbshop med Java
- Öva på OOP, arv, polymorfism och interfaces
- Lära sig filhantering och användarinteraktion

## Funktionalitet
- Lägga till nya produkter
- Lista alla produkter
- Visa information om en produkt via `articleNumber`
- Användargränssnitt via `UI`-interface (Scanner)
- Produkterna sparas till och läses från fil

## Struktur
- `Product` – abstrakt klass med fälten `articleNumber`, `title`, `price`, `description`
- Subklasser av `Product` implementerar `category()`
- UI-interface – hanterar input/output
- Huvudklass som koordinerar applikationen och menyval
- Listor används för att hantera produkter polymorfiskt

## Teknik
- Java, OOP (klasser, arv, polymorfism, interfaces)
- Filhantering
