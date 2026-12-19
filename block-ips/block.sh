#!/usr/bin/env bash

SCRIPT_DIR=$(dirname "$0")

for i in $(cat $SCRIPT_DIR/block.list) ; do
  firewall-cmd --permanent --add-rich-rule="rule family='ipv4' source address='$i' reject"
done

firewall-cmd --reload
firewall-cmd --list-all
