# SubnetLab

Practise IPv4 subnetting and route selection offline.

## Try it

Use Python 3.12 from this directory.

### Lab 1 · Four campus VLANs

Run `python lab.py 192.0.2.0/24 26 --lookup 192.0.2.130`. Assign one subnet each to staff, students, guests and labs. Expect 62 usable addresses per VLAN and a guest match at 192.0.2.128/26. Assign the first usable guest address (192.0.2.129) to the gateway.

### Lab 2 · Longest prefix

Run `python -c "from lab import route; print(route('192.0.2.130', ['0.0.0.0/0','192.0.2.0/24','192.0.2.128/26']))"`. Expect /26. Remove that route and predict the result. The /24 wins because it matches more leading bits than the default route.
