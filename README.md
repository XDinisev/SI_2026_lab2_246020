# SI_2026_lab2_246020

Христијан Динишев, 246020

## Control Flow Graph

### searchBookByTitle
![searchBookByTitleCFG](searchBookByTitleCFG.png)

### borrowBook
![borrowBookCFG](borrowBookCFG.png)

## Цикломатска комплексност

Се пресметува по формулата V(G) = P + 1, каде P е бројот на предикатни јазли.

### searchBookByTitle

Предикати: `title.isEmpty()`, `for` јамка, `equalsIgnoreCase(title)`, `!isBorrowed()`, `results.isEmpty()`. P = 5.

V(G) = 5 + 1 = **6**

### borrowBook

Предикати: `title.isEmpty()`, `author.isEmpty()`, `for` јамка, `equalsIgnoreCase(title)`, `equalsIgnoreCase(author)`, `!isBorrowed()`. P = 6.

V(G) = 6 + 1 = **7**

## Every Statement — searchBookByTitle

| # | Влез | Резултат | Покриени линии |
|---|------|----------|----------------|
| 1 | `""` | IllegalArgumentException | `throw` од првиот `if` |
| 2 | `"Non Existing Book"` | `null` | иницијализација на `results`, `for` јамка без додавање, `return null` |
| 3 | `"Clean Code"` | листа со книгата | `results.add(book)`, `return results` |

Тест 1 ја покрива линијата со исклучок. Тест 2 поминува низ празната јамка и враќа `null`. Тест 3 додава во `results` и го извршува последниот `return`.

Минимум: **3 теста**.

## Every Branch — borrowBook

Гранки во функцијата:

| Услов | True | False |
|--------|------|-------|
| `title.isEmpty() \|\| author.isEmpty()` | throw IllegalArgumentException | продолжува |
| `for` јамка | влегува | излегува без `return` → throw "Book not found" |
| `equalsIgnoreCase(title) && equalsIgnoreCase(author)` | влегува внатре | следна итерација |
| `!isBorrowed()` | `setBorrowed(true)` | throw "already borrowed" |

Тест случаи:

| # | Влез | Покриени гранки |
|---|------|-----------------|
| 1 | `("", "Author")` | првиот `if` = true |
| 2 | `("Unknown Book", "Unknown Author")` | првиот `if` = false, `for` влегува, внатрешен `if` = false, излез од `for` → throw "Book not found" |
| 3 | `("Clean Code", "Robert Martin")` | внатрешен `if` = true, `!isBorrowed()` = true |
| 4 | повторно `("Clean Code", "Robert Martin")` по тест 3 | `!isBorrowed()` = false → throw "already borrowed" |

Минимум: **4 теста**, по еден за секоја гранка што не може да се покрие со друго сценарио.

## Multiple Condition

За услов со n атомски подуслови, строгиот Multiple Condition бара 2ⁿ комбинации. За n = 2 тоа се 4 комбинации, но поради short-circuit некои комбинации се извршно идентични.

### searchBookByTitle — `equalsIgnoreCase(title) && !isBorrowed()`

A = `equalsIgnoreCase(title)`, B = `!isBorrowed()`.

| # | A | B | Сценарио | Резултат |
|---|---|---|----------|----------|
| 1 | T | T | "Java", не изнајмена | условот = true, се додава во резултати |
| 2 | T | F | "Java" по `setBorrowed(true)` | условот = false |
| 3 | F | F | пребарување "Python" кога во библиотеката е "Java" (веќе изнајмена) | условот = false |

Кога A = false, B не се пресметува, па (F, T) и (F, F) даваат ист извршен пат. Покриени се 3 различни комбинации.

### borrowBook — `title.isEmpty() || author.isEmpty()`

A = `title.isEmpty()`, B = `author.isEmpty()`.

| # | A | B | Тест | Резултат |
|---|---|---|------|----------|
| 1 | T | F | `("", "Author")` | условот = true → IllegalArgumentException |
| 2 | F | T | `("Java", "")` | условот = true → IllegalArgumentException |
| 3 | F | F | `("Java", "Author")` | условот = false, се влегува во `for`, throw "Book not found" |

Кога A = true, B не се пресметува, па (T, T) и (T, F) даваат ист извршен пат. Покриени се 3 различни комбинации.

Минимум по строг критериум: 4 за секој услов. Имплементирани: 3 за секој (различни извршни патишта).

