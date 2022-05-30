#!/bin/sh

sudo journalctl -u sshd | grep -i "failed" > failed.current

diff failed.last failed.current > failed.log

EXTRACT_ROOT=../extract-ips

java -jar $EXTRACT_ROOT/target/extract-ips-1.0.0-jar-with-dependencies.jar \
  --failed-log failed.log \
  --black-ips $EXTRACT_ROOT/black-ips.list \
  --white-ips $EXTRACT_ROOT/white-ips.list \
  --white-users $EXTRACT_ROOT/white-users.list > block.list

cat block.list | wc

mv failed.last failed.previous
mv failed.current failed.last
