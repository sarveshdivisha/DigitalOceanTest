FROM eclipse-temurin:21

WORKDIR /app

COPY JobMain.java .

RUN javac JobMain.java

CMD ["java", "JobMain"]