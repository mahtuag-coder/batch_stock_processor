
# 📘 **Stock Price Batch Processor (Spring Batch)**

## 📌 Overview

This project is a **Spring Boot + Spring Batch** application that reads stock price data from a CSV file, computes the daily return and profit/loss for each stock, and writes the processed results into a new CSV output file.

This is a step-by-step learning project that demonstrates:

* Chunk-oriented processing
* CSV reader, processor, and writer configuration
* Spring Batch job execution lifecycle
* Spring Batch 5–compatible Job/Step configuration
* H2 in-memory metadata management

---

## 🔧 **How It Works**

### 1️⃣ **Reader (FlatFileItemReader)**

Reads each line from `stocks-input.csv`
Maps:

```
stock,startingPrice,endingPrice
```

into a `StockInput` object.

---

### 2️⃣ **Processor (ItemProcessor)**

Receives each `StockInput` and calculates:

```
return = endingPrice - startingPrice
result = Profit or Loss
```

Outputs a `StockOutput` object.

---

### 3️⃣ **Writer (FlatFileItemWriter)**

Writes each `StockOutput` into:

```
src/main/resources/output/stocks-output.csv
```

with the format:

```
Stock,Return,Result
AAPL,10.25,Profit
GOOG,-9.75,Loss
TSLA,50.00,Profit
...
```

---

### 4️⃣ **Step (chunk-oriented processing)**

The batch processes data in chunks of 5 items:

```
Read 5 → Process 5 → Write 5 → Repeat
```

---

### 5️⃣ **Job Execution**

The job automatically runs at application startup due to:

```yaml
spring.batch.job.enabled=true
```

The job name is:

```
stockJob
```

---

## ⚙️ **Technologies Used**

* Java 17+
* Spring Boot 3.x
* Spring Batch 5.x
* H2 In-Memory Database
* Maven
* CSV (FlatFileItemReader / FlatFileItemWriter)

---

## 📦 **Setup Instructions**

### ✔ Clone the project

```bash
git clone <your-repo-url>
cd <project-folder>
```

### ✔ Build the project

```bash
mvn clean install
```

### ✔ Run the application

```bash
mvn spring-boot:run
```

or

```bash
java -jar target/stock-analysis-batch.jar
```

---

## 🗂 **Input File**

Place your CSV file here:

```
src/main/resources/input/stocks-input.csv
```

Example format:

```csv
stock,startingPrice,endingPrice
AAPL,120.25,135.10
GOOG,1500.75,1495.45
TSLA,200.10,250.20
```

---

## 📄 **Output File**

After the batch job runs, the processed CSV is generated at:

```
src/main/resources/output/stocks-output.csv
```

Example output:

```csv
Stock,Return,Result
AAPL,14.85,Profit
GOOG,-5.30,Loss
TSLA,50.10,Profit
```

---

## 🧪 **Viewing Batch Metadata (Optional)**

H2 Console URL:

```
http://localhost:8080/h2-console
```

JDBC URL:

```
jdbc:h2:mem:testdb
```

Use this to inspect Spring Batch tables:

* `BATCH_JOB_INSTANCE`
* `BATCH_JOB_EXECUTION`
* `BATCH_STEP_EXECUTION`
* etc.

---

## 🚀 **Future Enhancements**

You can extend this project with:

* Multi-threaded / partitioned processing
* Excel file reader/writer
* Database writer (MySQL/PostgreSQL)
* REST endpoint to trigger batch job
* Job scheduling (Cron / Kubernetes CronJob)
* Validation + error file writer

---

## 👨‍💻 **Author**

Gautham Deenadayalan

---

If you want, I can also generate:

* Architecture diagram
* Mermaid sequence-flow diagram
* Contributor guidelines
* API docs (if you add REST triggers later)
* Project logo

Just tell me!
