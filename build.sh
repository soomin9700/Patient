#!/bin/bash

set -e

echo " BUILD DE L'APPLICATION DE Patient"

BASE_DIR="$(cd "$(dirname "$0")" && pwd)"

FRAMEWORK_DIR="$BASE_DIR"
BUILD_DIR="$BASE_DIR/build"

# echo BASE_DIR: "$BASE_DIR"
# echo BUILD_DIR: "$BUILD_DIR"

WAR_DIR="$BASE_DIR/war"

WAR_FILE="$BASE_DIR/Patient.war"

FRAMEWORK_JAR="$FRAMEWORK_DIR/lib/test-framework.jar"

TOMCAT_HOME="$HOME/apache-tomcat-10.0.27/apache-tomcat-10.0.27"

SERVLET_API="$TOMCAT_HOME/lib/servlet-api.jar"

TOMCAT_WEBAPPS="$TOMCAT_HOME/webapps"

FRAMEWORK_LIB_DIR="$FRAMEWORK_DIR/lib"

CLASSPATH="$SERVLET_API"

for LIB in "$FRAMEWORK_LIB_DIR"/*.jar
do
    if [ -f "$LIB" ]; then
        CLASSPATH="$CLASSPATH:$LIB"
    fi
done


echo
echo "1. Nettoyage..."

rm -rf "$BUILD_DIR"
rm -rf "$WAR_DIR"
rm -f "$WAR_FILE"

mkdir -p "$BUILD_DIR"
mkdir -p "$WAR_DIR/WEB-INF/lib"
mkdir -p "$WAR_DIR/WEB-INF/classes"

echo
echo "2. Compilation de l'application..."

javac \
    -parameters \
    --release 17 \
    -cp "$CLASSPATH" \
    -d "$BUILD_DIR" \
    $(find "$BASE_DIR/src/main/java" -name "*.java")

echo "Compilation terminée."

echo
echo "3. Copie du framework..."

cp "$FRAMEWORK_JAR" \
   "$WAR_DIR/WEB-INF/lib/"

echo "Copie des bibliothèques du framework..."

for LIB in "$FRAMEWORK_LIB_DIR"/*.jar
do
    if [ -f "$LIB" ]; then
        cp "$LIB" "$WAR_DIR/WEB-INF/lib/"
        echo "Lib copiée : $LIB"
    fi
done


echo
echo "4. Copie du web.xml..."

cp "$BASE_DIR/src/main/webapp/WEB-INF/web.xml" \
   "$WAR_DIR/WEB-INF/"


echo
echo "Copie du template..."

cp -r "$BASE_DIR/src/main/webapp/WEB-INF/template" \
   "$WAR_DIR/WEB-INF/"



echo
echo "5. Copie des classes de l'application..."

cp -r "$BUILD_DIR"/* \
      "$WAR_DIR/WEB-INF/classes/"

echo
echo "6. Création du WAR..."

jar -cf "$WAR_FILE" \
    -C "$WAR_DIR" .

echo
echo "WAR créé :"
echo "$WAR_FILE"

echo
echo "7. Vérification de la version Java..."

find "$BUILD_DIR" -name "*.class" | head -1 | while read CLASS_FILE
do
    javap -verbose "$CLASS_FILE" 2>/dev/null | grep "major version"
done

echo
echo "8. Déploiement dans Tomcat..."

rm -rf "$TOMCAT_WEBAPPS/TestFramework"
rm -f "$TOMCAT_WEBAPPS/TestFramework.war"

cp "$WAR_FILE" "$TOMCAT_WEBAPPS/"

echo "WAR copié dans :"
echo "$TOMCAT_WEBAPPS/TestFramework.war"

echo
echo " BUILD + DEPLOIEMENT TERMINE"

echo
echo "9. Arrêt de Tomcat..."

"$TOMCAT_HOME/bin/shutdown.sh" || true

sleep 2

echo
echo "10. Déploiement du WAR..."

rm -rf "$TOMCAT_WEBAPPS/TestFramework"
rm -f "$TOMCAT_WEBAPPS/TestFramework.war"

cp "$WAR_FILE" "$TOMCAT_WEBAPPS/"

echo "WAR copié dans :"
echo "$TOMCAT_WEBAPPS/TestFramework.war"

echo
echo "11. Nettoyage des anciens logs..."

: > "$TOMCAT_HOME/logs/catalina.out"

echo
echo "12. Démarrage de Tomcat..."

"$TOMCAT_HOME/bin/startup.sh"

sleep 2

echo
echo "13. Logs Tomcat en temps réel"
echo "======================================"
echo "CTRL+C pour arrêter l'affichage des logs."
echo

tail -f "$TOMCAT_HOME/logs/catalina.out"