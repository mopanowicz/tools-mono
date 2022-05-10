#!/bin/sh

for i in `cat ./blocked-ips` ; do
  firewall-cmd --permanent --add-rich-rule="rule family='ipv4' source address='$i' reject"
done

firewall-cmd --reload
firewall-cmd --list-all
