/**
 * Tower of Hanoi with 4 Rods - Frame-Stewart Algorithm
 *
 * This implementation solves the Tower of Hanoi puzzle using 4 rods instead of 3,
 * which significantly reduces the number of moves required.
 *
 * The Frame-Stewart algorithm:
 * 1. Move the top k disks from source to an auxiliary rod using all 4 rods
 * 2. Move the remaining (n-k) disks from source to destination using only 3 rods
 * 3. Move the k disks from auxiliary to destination using all 4 rods
 */

#include <iostream>
#include <vector>
#include <cmath>
#include <iomanip>

struct Move {
    int disk;
    char source;
    char destination;
    
    Move(int d, char s, char dest) : disk(d), source(s), destination(dest) {}
};

/**
 * Calculate the optimal number of disks to move to auxiliary rod.
 * The optimal k ≈ n - round(√(2n + 1)) + 1
 */
int optimalK(int n) {
    if (n <= 1) {
        return 0;
    }
    return n - static_cast<int>(std::round(std::sqrt(2.0 * n + 1))) + 1;
}

/**
 * Classic 3-rod Tower of Hanoi recursive solution.
 * Time complexity: O(2^n - 1) moves
 */
void hanoi3Rods(int n, char source, char destination, char auxiliary, std::vector<Move>& moves) {
    if (n == 0) {
        return;
    }
    
    hanoi3Rods(n - 1, source, auxiliary, destination, moves);
    moves.emplace_back(n, source, destination);
    hanoi3Rods(n - 1, auxiliary, destination, source, moves);
}

/**
 * 4-rod Tower of Hanoi using Frame-Stewart algorithm.
 *
 * @param n           Number of disks to move
 * @param source      Source rod name
 * @param destination Destination rod name
 * @param aux1        First auxiliary rod name
 * @param aux2        Second auxiliary rod name
 * @param moves       Vector to collect the sequence of moves
 */
void hanoi4Rods(int n, char source, char destination, char aux1, char aux2, std::vector<Move>& moves) {
    if (n == 0) {
        return;
    }
    
    if (n == 1) {
        moves.emplace_back(1, source, destination);
        return;
    }
    
    int k = optimalK(n);
    
    // Step 1: Move top k disks from source to aux1 using all 4 rods
    hanoi4Rods(k, source, aux1, aux2, destination, moves);
    
    // Step 2: Move remaining (n-k) disks from source to destination using 3 rods
    // (aux1 is occupied, so we can only use source, destination, aux2)
    hanoi3Rods(n - k, source, destination, aux2, moves);
    
    // Step 3: Move k disks from aux1 to destination using all 4 rods
    hanoi4Rods(k, aux1, destination, source, aux2, moves);
}

/**
 * Solve Tower of Hanoi with 4 rods and return the sequence of moves.
 *
 * @param n Number of disks
 * @return  Vector of Move structs
 */
std::vector<Move> solveHanoi4Rods(int n) {
    std::vector<Move> moves;
    hanoi4Rods(n, 'A', 'D', 'B', 'C', moves);
    return moves;
}

/**
 * Print the moves in a readable format.
 */
void printMoves(const std::vector<Move>& moves) {
    for (size_t i = 0; i < moves.size(); ++i) {
        std::cout << "Move " << (i + 1) << ": Disk " << moves[i].disk
                  << " from rod " << moves[i].source
                  << " to rod " << moves[i].destination << std::endl;
    }
}

/**
 * Compare the number of moves between 3-rod and 4-rod solutions.
 */
void compareSolutions(int maxDisks = 10) {
    std::cout << "\n" << std::left
              << std::setw(8) << "Disks"
              << std::setw(15) << "3-Rod Moves"
              << std::setw(15) << "4-Rod Moves"
              << std::setw(12) << "Reduction" << std::endl;
    std::cout << std::string(50, '-') << std::endl;
    
    for (int n = 1; n <= maxDisks; ++n) {
        long long moves3Rod = (1LL << n) - 1;  // 2^n - 1
        auto moves4Rod = solveHanoi4Rods(n).size();
        double reduction = (moves3Rod > 0) 
            ? ((moves3Rod - static_cast<double>(moves4Rod)) / moves3Rod) * 100.0 
            : 0.0;
        
        std::cout << std::left
                  << std::setw(8) << n
                  << std::setw(15) << moves3Rod
                  << std::setw(15) << moves4Rod
                  << std::fixed << std::setprecision(1) << reduction << "%" << std::endl;
    }
}

int main() {
    std::cout << std::string(60, '=') << std::endl;
    std::cout << "Tower of Hanoi with 4 Rods - Frame-Stewart Algorithm" << std::endl;
    std::cout << std::string(60, '=') << std::endl;
    
    // Solve for a specific number of disks
    int n = 5;
    std::cout << "\nSolving for " << n << " disks:" << std::endl;
    std::cout << "Rods: A (source), B (auxiliary), C (auxiliary), D (destination)" << std::endl;
    std::cout << std::string(60, '-') << std::endl;
    
    std::vector<Move> moves = solveHanoi4Rods(n);
    printMoves(moves);
    
    std::cout << "\nTotal moves: " << moves.size() << std::endl;
    std::cout << "(3-rod solution would require " << ((1 << n) - 1) << " moves)" << std::endl;
    
    // Show comparison table
    std::cout << "\n" << std::string(60, '=') << std::endl;
    std::cout << "Comparison: 3-Rod vs 4-Rod Solutions" << std::endl;
    std::cout << std::string(60, '=') << std::endl;
    compareSolutions(10);
    
    return 0;
}
