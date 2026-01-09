# Exercice - Comprendre Java

1. Qui est le créateur du langage Java ?
James Gosling

2. Que signifie le slogan "Write Once, Run Anywhere" ?
Écrire une fois, exécuter partout. Un programme Java compilé peut tourner sur n'importe quelle plateforme qui a une JVM, sans modification du code.

3. Quel est le rôle de la JVM ?
La JVM (Java Virtual Machine) exécute le bytecode Java. Elle traduit le bytecode en instructions machine pour le système d'exploitation.

4. Expliquez la différence entre compilation et interprétation.
La compilation transforme le code source en code machine ou bytecode avant l'exécution. L'interprétation traduit et exécute le code ligne par ligne à l'exécution. Java utilise les deux : compilation en bytecode puis interprétation par la JVM.

5. Complétez le schéma suivant (description textuelle) :
Code Java → Compilation → Bytecode → JVM → Exécution

Quel est le rôle du bytecode ?
Le bytecode est un code intermédiaire produit par le compilateur Java. Il est portable et peut être exécuté par n'importe quelle JVM, indépendamment du système d'exploitation.

6. Pourquoi dit-on que Java est un langage portable ?
Parce que le bytecode Java peut s'exécuter sur n'importe quelle plateforme qui possède une JVM, sans modification du code source.

7. Expliquez le rôle de :
- public : accessible de partout
- static : appartient à la classe, pas à une instance
- void : ne retourne rien
- String[] args : tableau de chaînes contenant les arguments passés en ligne de commande

Que se passe-t-il si le nom du fichier est différent du nom de la classe ?
Erreur de compilation. Le nom du fichier doit correspondre exactement au nom de la classe publique.

8. Que produit la commande suivante ?
javac Bonjour.java
Elle compile le fichier Bonjour.java et produit le fichier Bonjour.class contenant le bytecode.

