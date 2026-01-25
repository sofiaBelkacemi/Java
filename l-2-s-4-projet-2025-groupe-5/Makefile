clean:
	rm -r docs/*
	rm -r classes/*
	rm -r tests/*.class
	rm -r tests/*/*.class

doc: 
	javadoc -sourcepath src -subpackages game -d docs

ares.jar: 
	jar cvfe jar/ares.jar game.Ares -C classes game 

demeter.jar: 
	jar cvfe jar/demeter.jar game.Demeter -C classes game 

cls:
	javac -sourcepath src src/game/*/*.java -d classes 
	javac -sourcepath src src/game/*.java -d classes 
	javac -classpath junit-console.jar:classes tests/*/*.java
	javac -classpath junit-console.jar:classes tests/*.java

test:
	java -jar junit-console.jar -classpath tests:classes -scan-classpath
