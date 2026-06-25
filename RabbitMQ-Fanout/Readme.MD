# Installation RabbitMQ

docker run -it --rm --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:4-management
# Ou encore créer un fichier docker-compose.yml

services:
    rabbitmq:
        image: rabbitmq:4-management
        container_name: rabbitmq-4-management
        ports:
            - 5672:5672 (pour permet d'effectuer des requêtes)
            - 15672:15672 (pour d'accéder à l'interface grafique de RabbitQM)



# Docker compose up -d

# Connecter à RabbitMQ:
## Cluster:
## Virtual Host:  
## Exchange
## Queues
## Fanout Exchange: Délivre le message à toutes les queues bindées
localhost:15672
Username: guest
Password. guest

# Créer un Exchange nomenclature il ne faut pas prendre le nom de l'application mais plus du message: entity suivi de l'action exemple user.new 
Exchange => add excahnge
# Créer une Queue
Queues and Streams => add Queue
Faire un binding entre Exchange et Queue
 ## Queue ack Mode: Automatic ack (Aquitement automatique message sera supprimer)

# Run Spring
mvn spring-boot:run