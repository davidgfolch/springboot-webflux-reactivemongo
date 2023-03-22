#!/bin/bash

LAN_IPS=$(hostname -I)
echo "LAN_IPS: $LAN_IP"
IFS=' ' read -ra ADDR <<< "$LAN_IPS"
export LAN_IP=${ADDR[0]}
echo "LAN_IP selected: $LAN_IP"
docker-compose up --build
