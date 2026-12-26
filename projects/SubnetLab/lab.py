"""Offline IPv4 exercises. No packets are sent."""
from ipaddress import IPv4Network, IPv4Address
from argparse import ArgumentParser

def plan(cidr, prefix):
    network = IPv4Network(cidr)
    if not network.prefixlen <= prefix <= min(network.prefixlen + 10, 30):
        raise ValueError("Choose up to 1024 equal subnets, with prefix <= 30")
    return [(str(n), str(n[1]), str(n[-2]), str(n.broadcast_address), n.num_addresses - 2)
            for n in network.subnets(new_prefix=prefix)]

def route(address, routes):
    matches = [IPv4Network(r) for r in routes if IPv4Address(address) in IPv4Network(r)]
    return max(matches, key=lambda n: n.prefixlen, default=None)

if __name__ == "__main__":
    parser = ArgumentParser()
    parser.add_argument("network")
    parser.add_argument("prefix", type=int)
    parser.add_argument("--lookup")
    args = parser.parse_args()
    rows = plan(args.network, args.prefix)
    print("Subnet | First | Last | Broadcast | Usable")
    for row in rows:
        print(*row, sep=" | ")
    if args.lookup:
        print("Matching subnet:", route(args.lookup, [row[0] for row in rows]))
