package com.example.moneymate.controller

import com.example.moneymate.dto.WalletRequest
import com.example.moneymate.dto.WalletResponse
import com.example.moneymate.service.WalletService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/wallets")
class WalletController(private val walletService: WalletService) {

    @GetMapping
    fun getAllWallets(): ResponseEntity<List<WalletResponse>> {
        return ResponseEntity.ok(walletService.getAllWallets())
    }

    @PostMapping
    fun createWallet(@RequestBody request: WalletRequest): ResponseEntity<WalletResponse> {
        return ResponseEntity.ok(walletService.createWallet(request))
    }
}
