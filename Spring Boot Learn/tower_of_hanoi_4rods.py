"""
Tower of Hanoi with 4 Rods - Frame-Stewart Algorithm

This implementation solves the Tower of Hanoi puzzle using 4 rods instead of 3,
which significantly reduces the number of moves required.

The Frame-Stewart algorithm:
1. Move the top k disks from source to an auxiliary rod using all 4 rods
2. Move the remaining (n-k) disks from source to destination using only 3 rods
3. Move the k disks from auxiliary to destination using all 4 rods

The optimal k minimizes: F(k) + T(n-k) + F(k)
where F(n) is the 4-rod solution and T(n) = 2^n - 1 is the 3-rod solution.
"""

import math


def optimal_k(n: int) -> int:
    """
    Calculate the optimal number of disks to move to auxiliary rod.
    The optimal k ≈ n - round(√(2n + 1)) + 1
    """
    if n <= 1:
        return 0
    return n - round(math.sqrt(2 * n + 1)) + 1


def hanoi_3rods(n: int, source: str, destination: str, auxiliary: str, moves: list) -> None:
    """
    Classic 3-rod Tower of Hanoi recursive solution.
    Time complexity: O(2^n - 1) moves
    """
    if n == 0:
        return
    
    hanoi_3rods(n - 1, source, auxiliary, destination, moves)
    moves.append((n, source, destination))
    hanoi_3rods(n - 1, auxiliary, destination, source, moves)


def hanoi_4rods(n: int, source: str, destination: str, aux1: str, aux2: str, moves: list) -> None:
    """
    4-rod Tower of Hanoi using Frame-Stewart algorithm.
    
    Args:
        n: Number of disks to move
        source: Source rod name
        destination: Destination rod name
        aux1: First auxiliary rod name
        aux2: Second auxiliary rod name
        moves: List to collect the sequence of moves
    """
    if n == 0:
        return
    
    if n == 1:
        moves.append((1, source, destination))
        return
    
    k = optimal_k(n)
    
    # Step 1: Move top k disks from source to aux1 using all 4 rods
    hanoi_4rods(k, source, aux1, aux2, destination, moves)
    
    # Step 2: Move remaining (n-k) disks from source to destination using 3 rods
    # (aux1 is occupied, so we can only use source, destination, aux2)
    hanoi_3rods(n - k, source, destination, aux2, moves)
    
    # Step 3: Move k disks from aux1 to destination using all 4 rods
    hanoi_4rods(k, aux1, destination, source, aux2, moves)


def solve_hanoi_4rods(n: int) -> list:
    """
    Solve Tower of Hanoi with 4 rods and return the sequence of moves.
    
    Args:
        n: Number of disks
        
    Returns:
        List of tuples (disk_number, from_rod, to_rod)
    """
    moves = []
    hanoi_4rods(n, 'A', 'D', 'B', 'C', moves)
    return moves


def print_moves(moves: list) -> None:
    """Print the moves in a readable format."""
    for i, (disk, source, dest) in enumerate(moves, 1):
        print(f"Move {i}: Disk {disk} from rod {source} to rod {dest}")


def compare_solutions(max_disks: int = 10) -> None:
    """Compare the number of moves between 3-rod and 4-rod solutions."""
    print(f"\n{'Disks':<8}{'3-Rod Moves':<15}{'4-Rod Moves':<15}{'Reduction':<12}")
    print("-" * 50)
    
    for n in range(1, max_disks + 1):
        moves_3rod = 2 ** n - 1
        moves_4rod = len(solve_hanoi_4rods(n))
        reduction = ((moves_3rod - moves_4rod) / moves_3rod) * 100 if moves_3rod > 0 else 0
        print(f"{n:<8}{moves_3rod:<15}{moves_4rod:<15}{reduction:.1f}%")


def main():
    print("=" * 60)
    print("Tower of Hanoi with 4 Rods - Frame-Stewart Algorithm")
    print("=" * 60)
    
    # Solve for a specific number of disks
    n = 5
    print(f"\nSolving for {n} disks:")
    print(f"Rods: A (source), B (auxiliary), C (auxiliary), D (destination)")
    print("-" * 60)
    
    moves = solve_hanoi_4rods(n)
    print_moves(moves)
    
    print(f"\nTotal moves: {len(moves)}")
    print(f"(3-rod solution would require {2**n - 1} moves)")
    
    # Show comparison table
    print("\n" + "=" * 60)
    print("Comparison: 3-Rod vs 4-Rod Solutions")
    print("=" * 60)
    compare_solutions(10)


if __name__ == "__main__":
    main()
