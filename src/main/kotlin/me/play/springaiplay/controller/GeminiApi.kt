package me.play.springaiplay.controller

import mu.KotlinLogging
import org.springframework.ai.chat.client.ChatClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/gemini")
class GeminiApi(
    private val builder: ChatClient.Builder
) {
    private val log = KotlinLogging.logger {}

    @GetMapping("/ask")
    fun ask(@RequestParam question: String) {
        // response에 대해서는 1회성만 사용 가능함.
        val response = builder.build().prompt(question).call()

        // 모델 응답, 메타데이터, usage (토큰 사용량) 등 확인
        val chatResponse = response.chatResponse()
        val metadata = chatResponse?.metadata
        log.info { "metadataId : ${metadata?.id} <> metadataModel : ${metadata?.model}" }
        val result = chatResponse?.result
        log.info { "messageType : ${result?.output?.messageType} <> text : ${result?.output?.text}" }

        // spring ai wrapper 타입 리턴. 고급 기능 사용 시 사용
//        val chatClientResponse = response.chatClientResponse()

        // 가장 간단한 방식. 순수 텍스트만 제공
//        val content = response.content()
//        log.info { "content : ${content}" }
    }

}