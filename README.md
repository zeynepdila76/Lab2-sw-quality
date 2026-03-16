# Lab 2 – Software Quality Evaluation (ISO/IEC 25010)

This project implements a software quality evaluation system based on the ISO/IEC 25010 software quality model.

## Project Structure

src/
- Criterion.java
- QualityDimension.java
- SWSystem.java
- SWSystemData.java
- Main.java

## Description

The program evaluates the quality of software systems using several quality dimensions and metrics.

Concepts used in this project:
- Object-Oriented Programming (OOP)
- Java Collections (ArrayList, HashMap)
- Weighted average score calculation
- ISO/IEC 25010 software quality model

## How the Program Works

1. Software systems are created inside `SWSystemData`.
2. Each system contains multiple **QualityDimensions**.
3. Each dimension contains several **Criteria (metrics)**.
4. Metric values are assigned in the `Main` class.
5. The program calculates:
    - Metric scores
    - Dimension scores
    - Overall quality score
6. A quality evaluation report is printed to the console.

## Example System

ShopSphere v3.2.1 (Web)

Quality dimensions evaluated:
- Functional Suitability
- Reliability
- Performance Efficiency
- Maintainability

## Output

The program prints a **Software Quality Evaluation Report** including:
- Metric scores
- Dimension scores
- Overall quality score
- Weakest quality characteristic
- Gap analysis

## ISO 25010 / ISO 25023 Metrics Used

| Quality Characteristic | ISO Code | Metric |
|-----------------------|---------|--------|
| Functional Suitability | QC.FS | Functional Completeness Ratio |
| Functional Suitability | QC.FS | Functional Correctness Ratio |
| Reliability | QC.RE | Availability Ratio |
| Reliability | QC.RE | Defect Density |
| Performance Efficiency | QC.PE | Response Time |
| Performance Efficiency | QC.PE | CPU Utilisation Ratio |
| Maintainability | QC.MA | Test Coverage Ratio |
| Maintainability | QC.MA | Cyclomatic Complexity |