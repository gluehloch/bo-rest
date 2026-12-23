#!/bin/bash

# Another possible maven property: 2026-12-22T20:48:25Z
timestamp=$(date +%s)
scp ./target/betoffice-war-1.7.0.war boprod.tdkb2:~/download/betoffice-war-1.7.0.war

ssh boprod.tdkb2 <<'ENDSSH'
    rm -f ~/webapps/betoffice-war.war
    sleep 15
    cp ~/download/betoffice-war-1.7.0.war ~/webapps/betoffice-war.war
ENDSSH
exit 0;
