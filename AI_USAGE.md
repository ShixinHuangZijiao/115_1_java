# AI 使用紀錄

## 2026-12-17｜需求規格、類別設計與專案初始化

- 工具：ChatGPT。
- 詢問內容：整理校園午餐預訂系統的 G1 規格、使用者故事、驗收條件、類別圖與設計理由，並建立本機專案結構。
- 使用內容：將 3 個使用者故事、9 條驗收條件與 6 個類別的設計整理至 spec.md。本次未生成 Java 程式碼，也未執行驗收測試。
- 組員確認：G1 互審已通過。第 5 節的設計請各功能負責人在實作前核對；如有修改或未採用的建議，請記下理由。


## 2026-12-17｜US-1 查詢餐盒

- 工具：ChatGPT。
- 詢問內容：如何在 IntelliJ IDEA 建立餐盒類別、查詢服務、可執行的主程式，以及如何用程式檢查 3 條查詢驗收條件。
- 採用的建議：用抽象類別 `MealBox` 放共用欄位，讓 `RegularMealBox` 與 `LimitedMealBox` 各自覆寫每人上限，並放進同一個 `ArrayList<MealBox>`；由 `ReservationService.query()` 判斷回傳訊息，由 `Main` 處理主控台輸入輸出。AI 提供範例程式，組員在 IntelliJ IDEA 建檔、貼入並執行。
- 除錯與修改：第一次執行 `Main.java` 時，編譯器顯示 `cannot find symbol: class ArrayList`。ChatGPT 根據錯誤畫面指出 `Main.java` 缺少 `import java.util.ArrayList;`，組員補上後重新執行。
- 驗證方式：在 IntelliJ IDEA 執行 `Main`，輸入 `R01`，顯示「雞腿飯，剩餘 3 份」，正常結束。再執行 `AcceptanceCheck.java`，分別驗證 AC-1.1 有庫存、AC-1.2 已售完、AC-1.3 查無餐盒；每個測試使用獨立的初始資料並比對預期文字。實際結果：**3/3 PASS**。
- 本次範圍：只完成並驗證 US-1。預訂（US-2）、取消（US-3）及其驗收測試不列入這次結果。
