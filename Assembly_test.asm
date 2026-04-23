section .data
    a dq 7       ; first number (a = 7)
    b dq 5       ; second number (b = 5)
    result dq 0  ; place to store a + b

section .text
    global _start

_start:
    ; Load a into register
    mov rax, [a]

    ; Add b to rax
    add rax, [b]

    ; Store result (a + b)
    mov [result], rax

    ; Exit program
    mov rax, 60     ; syscall: exit
    xor rdi, rdi    ; exit code 0
    syscall
