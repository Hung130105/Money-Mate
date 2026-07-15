package com.example.moneymate.controller

import com.example.moneymate.dto.TransactionRequest
import com.example.moneymate.dto.TransactionResponse
import com.example.moneymate.service.TransactionService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/transactions")
class TransactionController(private val transactionService: TransactionService) {

    @GetMapping
    fun getAllTransactions(): ResponseEntity<List<TransactionResponse>> {
        return ResponseEntity.ok(transactionService.getAllTransactions())
    }

    @PostMapping
    fun createTransaction(@RequestBody request: TransactionRequest): ResponseEntity<TransactionResponse> {
        return ResponseEntity.ok(transactionService.createTransaction(request))
    }
}
