#!/usr/bin/env bash

SCRIPT_DIR=$(dirname "$0")

function firewall_cmd() {
  cmd="firewall-cmd $*"
  # echo $cmd
  `$cmd`
}

for i in $(cat $SCRIPT_DIR/block.list) ; do
  firewall_cmd --permanent --add-rich-rule="rule family='ipv4' source address='$i' reject"
done

firewall_cmd --reload
firewall_cmd --list-all
