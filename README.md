# Employee Management System

[![Employee CI](https://github.com/TheNightMan250/SE423L-Task11/actions/workflows/ci.yml/badge.svg)](https://github.com/TheNightMan250/SE423L-Task11/actions/workflows/ci.yml)

SE423L Task 11 computes annual base pay and a separate bonus for an employee.

## Build and run

Use JDK 21 and Maven 3.9.x. Run these commands from the directory containing pom.xml.

```sh
mvn clean
mvn compile
mvn test
mvn package
java -jar target/employee-management-1.0.0.jar "Sara Ali" 100000
```

Run the JAR without arguments for the same example. Supply a quoted name and a salary without thousands separators to try another employee.

| Monthly pay (Rs.) | Annual pay (Rs.) | Rate | Bonus (Rs.) |
| ---: | ---: | ---: | ---: |
| 80,000.00 | 960,000.00 | 10% | 8,000.00 |
| 100,000.00 | 1,200,000.00 | 15% | 15,000.00 |
| 120,000.00 | 1,440,000.00 | 15% | 18,000.00 |

Annual pay equals twelve monthly salaries. The bonus uses one month's pay as its base. Salaries below Rs. 100,000 receive 10%. The threshold itself qualifies for 15%. BigDecimal keeps calculations decimal, with half-up rounding to the nearest paisa for bonuses. Salary must be positive and representable in whole paisa. Missing salaries and blank names are rejected.

## Continuous integration

[Employee CI](https://github.com/TheNightMan250/SE423L-Task11/actions) runs on every push and on pull requests targeting main. Maven runs the JUnit suite before packaging. A successful build uploads the executable JAR.

The boundary test isolates the difference between < and <=. If the lower bracket includes Rs. 100,000, the calculated bonus drops from Rs. 15,000 to Rs. 10,000 and the build fails.
