package br.senac.sp.batalha;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BatalhaController {

    // declarar um atributo jogador
    Jogador jogador1;
    // declarar um atributo inimigo
    Jogador inimigo1;
    
    @GetMapping
    public String index() {
        // apagar a instancia do jogador
        jogador1 = null;
        // apagar a instancia do inimigo
        inimigo1 = null;
        return "index";
    }

    @PostMapping("jogador")
    public String criarJogador(String nome, int vida, int ataque, int defesa, Model model) {
        jogador1 = new Jogador(nome, vida, ataque, defesa );
        return "redirect:batalha";
    }

    @GetMapping("batalha")
    public String batalha(Model model) {
        // se jogador for nulo, redireciona para /
        if (jogador1 == null) {
            return "index";
        }
        // se inimigo for nulo, cria utilizar método de jogador aleatório
        if (inimigo1 == null) {
            inimigo1 = randomJogador();
        }
         model.addAttribute("jogador", jogador1);
         model.addAttribute("inimigo", inimigo1);

        return "batalha";
    }

    @PostMapping("turno")
    public String turno( Model model) {
         model.addAttribute("jogador", jogador1);
        return "batalha";
    }

    @PostMapping("batalha")
    public String batalha(RedirectAttributes redirect){
        String msg = "";
        // jogador ataca o inimigo
        msg = jogador1.atacar(inimigo1);
        // inimigo ataca o jogador
        msg += inimigo1.atacar(jogador1);
        // variável msg recebe o returno dos dois métodos
        redirect.addFlashAttribute("msg", msg);
        return "redirect:batalha";
    }

     private Jogador randomJogador() {
         String[] nomes = {"Abysscaller", "Soulbinder", "Voxanomaly", "Galefiend", "Gigglegore"};
         int vida = (int) (Math.random() * 50) + 1;
         int ataque = (int) (Math.random() * 20) + 1;
         int defesa = (int) (Math.random() * 10) + 1;
         int i = (int) (Math.random() * nomes.length);
         return new Jogador(nomes[i], vida, ataque, defesa);
     }
}
