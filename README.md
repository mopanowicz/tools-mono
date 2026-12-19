# tools-mono

Monorepo zawierające niezależne narzędzia i małe aplikacje webowe ze wspólną historią Git.

## Projekty

| Katalog | Opis | Dokumentacja |
| :--- | :--- | :--- |
| `block-ips/` | Skrypty powłoki (`firewall-cmd`) do blokowania i porównywania list adresów IP. | [block-ips/NOTES.md](block-ips/NOTES.md) |
| `extract-ips/` | Narzędzie Java/Maven do wyciągania adresów IP z logów z obsługą czarnej/białej listy. | [extract-ips/NOTES.md](extract-ips/NOTES.md) |
| `insomnia/` | Narzędzie CLI (Java/Quarkus) zapobiegające usypianiu systemu. | [insomnia/README.md](insomnia/README.md) |
| `loop-timer/` | Aplikacja interwałowego timera (Angular + TypeScript + Vitest) z sygnalizacją dźwiękową i wibracją. | [loop-timer/README.md](loop-timer/README.md) |
| `wait-for-db/` | Narzędzie Java/Maven (JDBC) oczekujące na dostępność bazy danych. | [wait-for-db/README.md](wait-for-db/README.md) |
| `zakupy-z-ai/` | Lokalna aplikacja webowa (Python 3 + SQLite) do zarządzania listami zakupów domowych, sklepami i półkami. | [zakupy-z-ai/README.md](zakupy-z-ai/README.md) |

## Konwencja commitów

Wszystkie commity w tym repozytorium stosują prefiks wskazujący projekt (dokładną nazwę podkatalogu) oraz opis zaczynający się od **małej litery**:

```text
<katalog>: <krótki opis w trybie rozkazującym>
```

### Zasady
- **Prefiks projektu**: używaj dokładnie nazwy podkatalogu (`block-ips`, `extract-ips`, `insomnia`, `loop-timer`, `wait-for-db`, `zakupy-z-ai`).
- **Zmiany wspólne / przekrojowe**: dla plików w katalogu głównym lub zmian obejmujących całe repozytorium używaj prefiksu `repo:`.
- **Jeden commit = jeden projekt**: nie mieszaj w jednym commicie niepowiązanych zmian z różnych projektów.
- **Styl opisu**: język angielski, tryb rozkazujący, pierwsza litera po dwukropku mała, pierwsza linia do ~72 znaków. Dodatkowy kontekst (*dlaczego*) umieszczaj po pustej linii w treści commita.

### Przykłady
```text
zakupy-z-ai: add CSV export
loop-timer: prevent duplicate tick on reset
repo: add root README
```

### Przydatne komendy Git
```bash
# Historia wybranego projektu
git log --oneline -- zakupy-z-ai/
git log --oneline -- loop-timer/

# Filtrowanie po prefiksie w opisie commita
git log --oneline --grep="^loop-timer:"
```
