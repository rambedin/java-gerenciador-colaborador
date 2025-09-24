package br.com.sistema.api.adapter.in.web.colaborador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sistema.api.application.port.inbound.AdmiteColaboradorUseCase;
import lombok.RequiredArgsConstructor;

@CrossOrigin
@RestController
@RequestMapping("/colaborador")
@RequiredArgsConstructor
public class ColaboradorController {
	
	private final AdmiteColaboradorUseCase admiteColaboradorUseCase;
	
	@Autowired
	private ColaboradorMapper mapper;
	
	@PostMapping
	public ResponseEntity salvar(@RequestBody ColaboradorRequest request) {
		try {
			admiteColaboradorUseCase.admitir(this.mapper.toDomain(request));
			return ResponseEntity.created(null).build();
		}
		catch (Exception e) {
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
	}
	
}
