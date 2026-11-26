# Zadanie: raporty pracowników

## Kontekst

Firma zatrudnia ludzi na różnych zasadach. Budujesz mały program, który obsługuje tych pracowników.

## Zasady

- Niczego nie liczymy: żadnych kwot, podatków ani dat. Każda czynność to jedna linijka tekstu, np. `Wynagrodzenie: wypłacone`.
- Nie ma jednej poprawnej odpowiedzi. Decyzje omawiamy na spotkaniu, więc zapisuj, dlaczego coś zrobiłeś.
- Nie są potrzebne: baza danych, pliki, obsługa błędnych danych wejściowych, testy jednostkowe.
- Sposób sprawdzania: w `main` tworzysz kilku pracowników różnych typów, wkładasz ich na jedną listę i uruchamiasz operacje dla wszystkich z tej listy.

## Typy pracowników

W firmie pracują osoby na trzech zasadach, ale firma rozważa też inne typy zatrudnienia. Na razie mamy:

| Typ | Co dotyczy tego pracownika |
|---|---|
| B2B | dostaje wynagrodzenie, wystawia fakturę |
| UoP (umowa o pracę) | dostaje wynagrodzenie, ma urlop, na koniec roku dostaje PIT-11 |
| Intern (stażysta) | dostaje wynagrodzenie |

Każdy pracownik ma imię, nazwisko i identyfikator (`id`). Dane trafiają do obiektu przy jego tworzeniu.

**Wymaganie:** dla każdego pracownika da się wygenerować raport, który wypisuje na konsolę dane osobowe i to, co dotyczy jego typu. Raport stażysty nie wspomina o fakturze ani urlopie, raport B2B nie wspomina o urlopie ani PIT-11, i tak dalej.

Przykładowy wynik dla pracownika B2B:

```
Raport: Anna Kowalska (id 7)
- Wynagrodzenie
- Faktura
```
## Wypłaty

Księgowość chce jedną operacją wypłacić wynagrodzenia wszystkim pracownikom z listy.

Dla każdego wypisz linijkę w formacie `Wypłacono wynagrodzenie: Imię Nazwisko (id)`.

## Urlopy

Dział HR chce jedną operacją wypisać listę osób, które mogą wziąć urlop.

Dla każdej takiej osoby wypisz Imię Nazwisko (id). Dotychczasowe operacje mają działać bez zmian.