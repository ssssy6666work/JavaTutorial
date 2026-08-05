# Java Fundamentals Training｜Java 基礎程式設計練習

這是將 Java 教學練習整理成可上傳 GitHub 的學習專案，內容涵蓋 Java 基礎語法、流程控制、陣列、方法、物件導向與多個小型實作。

原始檔案已重新整理為標準 Maven 目錄，並完成：

- 將 Big5／CP950 原始碼轉換成 UTF-8
- 移除不應提交到 GitHub 的 `.class` 編譯檔
- 加入 Maven `pom.xml`
- 加入 `.gitignore` 與 `.editorconfig`
- 加入 GitHub Actions 自動編譯
- 補齊 `A7.java` 缺少的 `人類.java`
- 修正部分輸入迴圈與二維陣列計算問題
- 保留原本的 Java 教學範例與中文輸出

---

## 學習內容

```text
Java 程式基本結構
變數與基本資料型態
System.out.print / println
Scanner 與 BufferedReader
if / else
switch
for / while / do-while
一維與二維陣列
方法參數與回傳值
亂數與 Math
Class、Object、欄位與方法
簡易 BMI、成績、通膨、價差與樂透程式
GitHub Actions CI
```

完整檔案說明請參考：

[`docs/LESSON_GUIDE.md`](docs/LESSON_GUIDE.md)

---

## 每個程式簡單說明

### 基礎語法

| 程式 | 功用 |
|---|---|
| `A1.java` | 輸出 Hello Java，練習 Java 主程式與基本輸出。 |
| `A2.java` | 練習 `print`、`println`、換行、字串串接與簡單運算。 |
| `A3.java` | 使用舊版 Java Applet 與 AWT 練習畫面繪圖。 |
| `A4.java` | 使用 `for` 迴圈與巢狀迴圈輸出排列結果。 |

### 輸入與流程控制

| 程式 | 功用 |
|---|---|
| `A5.java` | 輸入起始值與結束值，計算範圍內數字總和。 |
| `A5_1.java` | 使用 `Scanner` 與迴圈輸入工時並計算薪資。 |
| `A5_2.java` | 使用 `BufferedReader` 輸入資料並計算薪資。 |
| `A5_3.java` | 找出符合指定倍數的數字，並進行計數與加總。 |
| `A5_4.java` | 使用巢狀迴圈輸出星號圖形。 |
| `A5_5.java` | 計算成績總分與平均，並判斷是否及格。 |
| `A5_6.java` | 使用亂數產生指定範圍內的數字。 |
| `A5_7.java` | 製作猜數字程式，練習不同迴圈的使用方式。 |
| `A5_8.java` | 使用 `switch` 製作加、減、乘、除計算器。 |
| `A5_9.java` | 隨機產生加法題目，讓使用者輸入答案。 |
| `A5_10.java` | 進行加法、減法與乘法的連續練習。 |
| `A5_11.java` | 使用 `switch` 選擇不同難度的算術題目。 |

### 陣列與方法

| 程式 | 功用 |
|---|---|
| `A6.java` | 使用一維與二維陣列計算業務員的銷售業績。 |
| `A6_1.java` | 動態建立陣列，記錄商品價格與銷售數量。 |
| `A6_2.java` | 將陣列傳入方法，計算並找出最大值。 |
| `A6_3.java` | 使用不規則二維陣列與亂數，找出最大值和最小值。 |
| `A6_4.java` | 將輸入、顯示及計算功能拆成不同方法。 |

### 物件導向

| 程式 | 功用 |
|---|---|
| `A7.java` | 建立物件、修改物件資料並呼叫物件方法。 |
| `人類.java` | 定義人類物件的姓名、年齡等資料與行為。 |
| `衣服.java` | 定義衣服類別，練習欄位、方法與資料封裝。 |
| `房子.java` | 定義房子類別，設定並顯示房子的相關資料。 |

### 綜合練習

| 程式 | 功用 |
|---|---|
| `BMI計算.java` | 輸入身高和體重，計算 BMI 並判斷體位。 |
| `成績計算.java` | 輸入三科成績並計算總分。 |
| `通膨計算機.java` | 輸入不同時期的價格，計算價差與漲幅。 |
| `價差計算機.java` | 比較物價漲幅與薪資漲幅。 |
| `Loto.java` | 使用亂數產生不重複的樂透號碼並進行排序。 |
| `LotoDemo.java` | 執行樂透程式並顯示產生的號碼。 |

> `A3.java` 使用的是已淘汰的 Java Applet 技術，保留作為舊版 Java GUI 教學練習。

---

## 專案結構

```text
java-fundamentals-training
├── .github
│   └── workflows
│       └── java-ci.yml
├── docs
│   └── LESSON_GUIDE.md
├── src
│   └── main
│       └── java
│           └── com
│               └── renkai
│                   └── javatraining
│                       ├── A1.java
│                       ├── A2.java
│                       ├── ...
│                       ├── BMI計算.java
│                       ├── Loto.java
│                       ├── LotoDemo.java
│                       ├── 人類.java
│                       ├── 房子.java
│                       └── 衣服.java
├── .editorconfig
├── .gitignore
├── LICENSE
├── pom.xml
└── README.md
```

---

## 開發環境

- Java 8 以上
- Maven 3.8 以上
- Windows、macOS 或 Linux

確認版本：

```bash
java -version
javac -version
mvn -version
```

---

## 使用 Maven 編譯

在專案根目錄執行：

```bash
mvn clean compile
```

成功時會看到：

```text
BUILD SUCCESS
```

編譯結果會產生在：

```text
target/classes
```

---

## 執行練習程式

### Hello Java

```bash
java -cp target/classes com.renkai.javatraining.A1
```

### BMI 計算

```bash
java -cp target/classes com.renkai.javatraining.BMI計算
```

### 成績計算

```bash
java -cp target/classes com.renkai.javatraining.成績計算
```

### 通膨計算

```bash
java -cp target/classes com.renkai.javatraining.通膨計算機
```

### 樂透練習

```bash
java -cp target/classes com.renkai.javatraining.LotoDemo
```

---

## 不使用 Maven 的編譯方式

Windows CMD：

```cmd
mkdir out
javac -encoding UTF-8 -d out src\main\java\com\renkai\javatraining\*.java
java -cp out com.renkai.javatraining.A1
```

---

## GitHub Actions

每次 Push 或建立 Pull Request 時，GitHub Actions 會自動：

```text
下載專案
→ 安裝 Java 8
→ 執行 Maven clean compile
→ 顯示編譯成功或失敗
```

設定檔：

```text
.github/workflows/java-ci.yml
```

---

## 專案定位

本專案屬於 Java 基礎課程練習，重點是記錄學習過程與熟悉核心語法，不是完整的商業系統。

可展示的能力包括：

- Java 8 基礎語法
- 輸入與輸出處理
- 條件判斷與迴圈
- 陣列與方法
- 基礎物件導向
- Maven 專案結構
- Git、GitHub 與 CI 基礎

---

## GitHub Repository 建議名稱

```text
java-fundamentals-training
```
