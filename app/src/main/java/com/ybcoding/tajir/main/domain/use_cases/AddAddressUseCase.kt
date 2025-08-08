package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.main.domain.repo.MainRepo

class AddAddressUseCase(val repository: MainRepo) {
    suspend operator fun invoke(address: ShippingAddress) = repository.addAddress(address)
}