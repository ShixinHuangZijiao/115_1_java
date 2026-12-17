# 校園午餐預訂系統｜規格 v1.0.1

## 0. 團隊約定

1. 只使用第 1–10 週教過的 Java 語法，製作主控台程式。
2. 需求變動時，先更新規格及驗收條件，再修改程式。
3. 每次請 AI 協助實作，只處理一個使用者故事，並附上該故事的驗收條件與團隊約定。負責人須能解釋採用的程式碼，並在 `AI_USAGE.md` 記錄使用情況。
4. 每次提交程式碼前執行 `AcceptanceCheck`，確認當時已有的驗收測試全部通過；本版完成時應通過 9 條。

## 1. 背景

校園餐盒每天份數有限。若用口頭或紙本登記，學生不容易知道還剩幾份，取消時也可能忘了把份數加回去。本系統讓學生查詢、預訂及取消自己的預訂，並同步更新庫存。

## 2. 規則

| 編號 | 規則 |
|---|---|
| R1 | 只處理當天餐盒。程式啟動時設定 `R01` 雞腿飯（一般，3 份）、`R02` 限量咖哩飯（限量，2 份）。 |
| R2 | 一般餐盒每人每款最多 2 份，限量餐盒每人每款最多 1 份。 |
| R3 | 可以追加同款餐盒，但已訂份數加本次份數不得超過個人上限，本次份數也不得超過庫存。成功後累加已訂份數，並扣除本次份數。 |
| R4 | 只能取消本人對指定餐盒的預訂。一次取消該款全部份數，成功後移除該筆紀錄，將原訂份數加回庫存。 |
| R5 | 預訂依「餐盒存在 → 個人上限 → 庫存足夠」順序檢查，只回報第一個不符合的原因。取消先查餐盒，再查本人預訂。拒絕時，庫存與預訂紀錄皆不變。 |

## 3. 使用者故事與驗收條件

每條 AC 各自建立前提，不沿用上一條的庫存或紀錄。示範學生編號為 `S01`、`S02`。

### US-1 查詢剩餘份數｜負責人：＿＿＿＿

身為學生，我想查詢指定餐盒還剩幾份，以便決定要不要預訂。

| AC | 前提 | 操作 | 預期結果 |
|---|---|---|---|
| AC-1.1 | `R01` 剩 3 份。 | 查詢 `R01`。 | 「雞腿飯，剩餘 3 份」。 |
| AC-1.2 | `R02` 剩 0 份。 | 查詢 `R02`。 | 「限量咖哩飯，已售完」。 |
| AC-1.3 | 系統沒有 `R99`。 | 查詢 `R99`。 | 「查無此餐盒」。 |

### US-2 預訂餐盒｜負責人：陳家柔

身為學生，我想預訂指定餐盒和份數，以便保留我的午餐。

| AC | 前提 | 操作 | 預期結果 |
|---|---|---|---|
| AC-2.1 | `R01` 剩 2 份，`S01` 未訂此款。 | `S01` 訂 `R01` 2 份。 | 「預訂成功：雞腿飯 2 份」；`S01` 已訂 2 份，庫存剩 0 份。 |
| AC-2.2 | `R02` 剩 1 份，`S01` 已訂此款 1 份。 | `S01` 再訂 `R02` 1 份。 | 「此餐盒每人限訂 1 份」；`S01` 仍只訂 1 份，庫存仍剩 1 份。 |
| AC-2.3 | `R01` 剩 1 份，`S02` 未訂此款。 | `S02` 訂 `R01` 2 份。 | 「剩餘份數不足」；不新增預訂，庫存仍剩 1 份。 |

### US-3 取消預訂｜負責人：＿＿＿＿

身為學生，我想在不需要餐盒時取消自己的預訂，讓其他人可以預訂釋出的份數。

| AC | 前提 | 操作 | 預期結果 |
|---|---|---|---|
| AC-3.1 | `R01` 剩 0 份，`S01` 已訂 2 份。 | `S01` 取消 `R01`。 | 「取消成功：雞腿飯 2 份」；移除 `S01` 對此款的紀錄，庫存變成 2 份。 |
| AC-3.2 | `R01` 剩 2 份，`S01` 未訂；`S02` 已訂 1 份。 | `S01` 取消 `R01`。 | 「查無你的預訂」；`S02` 的紀錄及庫存均不變。 |
| AC-3.3 | `S01` 已成功取消 `R01`，庫存剩 2 份。 | `S01` 再取消一次 `R01`。 | 「查無你的預訂」；庫存仍是 2 份，不會再加回。 |

## 4. 操作、訊息與輸入契約

- **查詢**：輸入餐盒編號；有庫存顯示「<餐名>，剩餘 <N> 份」，無庫存顯示「<餐名>，已售完」。
- **預訂**：輸入學生編號、餐盒編號及份數；成功顯示「預訂成功：<餐名> <N> 份」。超過上限顯示「此餐盒每人限訂 <N> 份」；庫存不足顯示「剩餘份數不足」。
- **取消**：輸入學生編號及餐盒編號，不輸入份數；成功顯示「取消成功：<餐名> <N> 份」。本人沒有紀錄時顯示「查無你的預訂」。
- 學生編號使用預先建立的 `S01`、`S02`；餐盒編號為大寫 R 加兩位數字。格式正確但不存在的餐盒（如 `R99`），顯示「查無此餐盒」。
- 預訂份數只接受正整數。契約外輸入不在本階段驗收範圍。
- 契約外輸入的處理（不列入 AC）：份數不是正整數時顯示「請輸入正整數份數」，學生編號不是 `S01`、`S02` 時顯示「查無此學生」，選單輸入不存在的功能時顯示「查無此功能」。以上情況都不改變庫存與預訂紀錄。
- 不做登入、付款、部分取消、補貨、跨日預訂、取餐通知、GUI、網站、資料庫或檔案存取。

## 5. 設計

### 5.1 類別圖

~~~mermaid
classDiagram
    direction TB

    class Main {
        +main(String[] args) void
    }

    class ReservationService {
        -ArrayList~MealBox~ mealBoxes
        -ArrayList~Reservation~ reservations
        +query(String mealId) String
        +reserve(String studentId, String mealId) String
        +reserve(String studentId, String mealId, int quantity) String
        +cancel(String studentId, String mealId) String
        ~reservedQuantity(String studentId, String mealId) int
        -findMealBox(String mealId) MealBox
        -findReservation(String studentId, String mealId) Reservation
    }

    class MealBox {
        <<abstract>>
        -String id
        -String name
        -int remaining
        +getId() String
        +getName() String
        +getRemaining() int
        +getLimitPerStudent() int*
        ~deductStock(int quantity) void
        ~restoreStock(int quantity) void
    }

    class RegularMealBox {
        +getLimitPerStudent() int
    }

    class LimitedMealBox {
        +getLimitPerStudent() int
    }

    class Reservation {
        -String studentId
        -String mealId
        -int quantity
        +getStudentId() String
        +getMealId() String
        +getQuantity() int
        ~addQuantity(int quantity) void
    }

    Main ..> ReservationService : 呼叫
    ReservationService "1" --> "2" MealBox : 管理餐盒
    ReservationService "1" --> "0..*" Reservation : 管理預訂
    MealBox <|-- RegularMealBox
    MealBox <|-- LimitedMealBox
~~~

圖例：`-` 私有、`+` 公開、`~` 同套件可見、`*` 抽象方法。圖中省略建構子。`reservedQuantity()` 只供 `AcceptanceCheck` 核對已訂份數，不屬於主控台功能。

### 5.2 設計理由

| 規格需求 | 設計 | 理由 |
|---|---|---|
| 兩種餐盒都有編號、名稱、庫存，但個人上限不同（R1、R2）。 | `MealBox` 為抽象類別；`RegularMealBox` 和 `LimitedMealBox` 各自以 `@Override` 實作上限 2 及 1。 | 兩種餐盒存入同一個 `ArrayList<MealBox>`，預訂時透過 `getLimitPerStudent()` 取得個別上限，不需要以種類寫兩套流程。 |
| 追加同款需累加份數（R3）。 | 每組「學生編號＋餐盒編號」只保留一筆 `Reservation`。 | 查一筆就能知道累計份數；取消同一筆時也能取得完整份數。 |
| 只能取消本人預訂，失敗時資料不動（R4、R5）。 | 用學生編號和餐盒編號一起查紀錄。檢查全部完成後，才由 `ReservationService` 更新資料。 | 避免取消別人的預訂，或在操作遭拒後留下錯誤庫存。 |
| 同一預訂動作可指定數量或套用預設值（方法多載）。 | `reserve(studentId, mealId)` 預設 1 份，轉呼叫 `reserve(studentId, mealId, quantity)`。 | 共用同一套驗證。這是程式內的方法多載，主控台仍依第 4 節輸入份數。 |
| 以主控台操作。 | `Main` 負責輸入、選單和顯示；`ReservationService` 負責業務規則。 | 測試可直接呼叫服務，不必模擬鍵盤操作。 |

### 5.3 功能流程與驗收

1. **US-1**：查餐盒，依查無、售完、有庫存回傳訊息，不修改資料。
2. **US-2**：查餐盒及本人已訂份數，依 R5 檢查；成功才新增或累加預訂並扣庫存。
3. **US-3**：查餐盒及本人預訂；成功才移除整筆預訂並加回原訂份數。
4. `src/AcceptanceCheck.java` 一條 AC 對應一個方法（AC-1.1 → `ac11()`，依此類推到 `ac33()`），各自建立初始資料，逐條印出 PASS／FAIL，最後印出「通過 9 / 9 條」。除了訊息，也須核對庫存與紀錄；例如 AC-3.2 確認他人紀錄不變，AC-3.3 確認不會重複加庫存。

## 版本紀錄

| 版本 | 變更 |
|---|---|
| v0.1 | 建立 G1 草稿：3 個使用者故事、9 條驗收條件。 |
| v1.0 | G1 互審通過；補上類別圖、設計理由及驗收方式，保留原 9 條驗收條件。 |
| v1.0.1 | 不改 AC：§4 寫明契約外輸入的訊息；類別圖補上測試用的 `reservedQuantity()`；§5.3 寫明一條 AC 對應一個驗收方法。 |
