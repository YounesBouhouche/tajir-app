package com.ybcoding.tajir.main.domain.use_cases

import android.net.Uri
import com.ybcoding.tajir.main.domain.repo.MainRepo

class SetUserImageUseCase(private val repository: MainRepo) {
    suspend operator fun invoke(uri: Uri) = repository.setUserImage(uri)
}