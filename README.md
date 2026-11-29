# Java Hill Cipher (`2x2` & `3x3` Matrix Encryption)

A Java implementation of Lester S. Hill's polygraphic substitution cipher supporting both **2×2** and **3×3** key matrices, modular matrix inversion over $\mathbb{Z}_{26}$, and automated key invertibility validation.

---

## Key Features

- **Interactive CLI (`Lab3.java`):**
  1. **Encrypt `2x2`:** Encrypts plaintext digrams using a user-defined $2 \times 2$ integer key matrix.
  2. **Decrypt `2x2`:** Computes the modular inverse key matrix and decrypts $2 \times 2$ ciphertext blocks.
  3. **Encrypt `3x3`:** Encrypts plaintext trigrams using a user-defined $3 \times 3$ integer key matrix.
  4. **Decrypt `3x3`:** Computes the $3 \times 3$ cofactor/adjugate inverse modulo 26 and recovers the original plaintext.
- **Input Normalization & Padding (`hillcipher.java`):**
  - Automatically strips whitespace from input strings (`replaceAll("\\s+", "")`) and normalizes alphabetic characters to `0–25` indices.
  - Pads incomplete message blocks with `'X'` when input length is not divisible by the block size (`2` or `3`).
- **Key Invertibility Enforcement ($\gcd(\det(K), 26) = 1$):**
  - Validates that the key matrix determinant is non-zero and coprime to `26` before decryption, preventing non-injective many-to-one ciphertext collisions when a modular multiplicative inverse does not exist.

---

## Cryptographic & Linear Algebra Mechanics

1. **Block Encryption ($C \equiv K \cdot P \pmod{26}$):**
   - Splits normalized plaintext into column vectors of size $n \in \{2, 3\}$ and multiplies each vector by the $n \times n$ key matrix $K$ modulo `26`.
2. **Modular Determinant & Multiplicative Inverse:**
   - Computes $\det(K)$ and normalizes negative remainders into $[0, 25]$ via `(det % 26 + 26) % 26`.
   - Searches $\mathbb{Z}_{26}^*$ for $\det(K)^{-1}$ such that $(\det(K) \cdot \det(K)^{-1}) \equiv 1 \pmod{26}$.
3. **Adjugate Matrix Construction ($K^{-1} \equiv \det(K)^{-1} \cdot \text{adj}(K) \pmod{26}$):**
   - **2×2 Inverse:** Swaps main diagonal elements and negates off-diagonal entries ($\begin{bmatrix} d & -b \\ -c & a \end{bmatrix}$), multiplying each entry by $\det(K)^{-1} \bmod 26$.
   - **3×3 Inverse:** Computes all nine $2 \times 2$ minor cofactors with alternating checkerboard signs, scales by $\det(K)^{-1}$, and normalizes every entry modulo `26`.

---

## Project Structure

    Java-Hill-Cipher/
    ├── Lab3.java          # Interactive CLI menu, whitespace sanitization, and matrix input prompts
    └── hillcipher.java    # Core 2x2 & 3x3 encryption/decryption engine and mod-26 matrix inverter

---

## Compilation & Usage

Because both classes belong to `package lab3;`, compile with `-d .` to generate the package directory automatically:

    javac -d . Lab3.java hillcipher.java
    java lab3.Lab3
