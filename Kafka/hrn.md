docker-compose up -d

docker ps

docker exec -it kafka bash

docker exec -it kafka-kafka-1 bash


docker run --rm -it confluentinc/cp-kafka:7.6.1 bash

###
Utilise un conteneur client Kafka officiel (recommandé) :

docker run --rm -it confluentinc/cp-kafka:7.6.1 bash

Puis dedans :

kafka-topics --bootstrap-server host.docker.internal:9092 --list
###