FROM clojure:lein-2.11.2

WORKDIR /app

COPY project.clj ./
RUN lein deps

COPY . .

EXPOSE 8080

CMD ["lein", "run", "-m", "pecunia.core"]
