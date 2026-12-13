// Listas usadas nos filtros.
const ELEMENTOS = ["Terra", "Fogo", "Água", "Natureza", "Elétrico", "Gelo", "Metal", "Trevas", "Luz", "Guerra", "Puro",
  "Lenda", "Primal", "Vento", "Tempo", "Magia", "Caos", "Felicidade", "Sonho", "Beleza", "Alma", "Antigo"];
const RARIDADES = ["Comum", "Raro", "Muito raro", "Épico", "Lendário", "Heroico", "Mítico"];
const FONTES = ["Reprodução", "Loja", "Evento", "Recompensa", "Mundo Antigo"];

// DRAGÕES DE EXEMPLO (inventados). Troque pelos dados reais.
// Campos opcionais: imagem: "imagens/nome.png" e descricao: "texto"
const DRAGOES = [
  { nome: "Brasalto",     elementos: ["Fogo", "Terra"],      raridade: "Raro",       fontes: ["Reprodução", "Loja"],
    descricao: "Vive entre rochas quentes e guarda calor nas escamas." },
  { nome: "Marulho",      elementos: ["Água"],               raridade: "Comum",      fontes: ["Loja"],
    descricao: "Nada em águas rasas e gosta de brincar com as ondas." },
  { nome: "Folhagem",     elementos: ["Natureza"],           raridade: "Comum",      fontes: ["Loja"],
    descricao: "Se esconde nas copas das árvores e cuida dos brotos." },
  { nome: "Pedregulho",   elementos: ["Terra"],              raridade: "Comum",      fontes: ["Loja"],
    descricao: "Calmo e resistente, dorme tanto que parece uma pedra." },
  { nome: "Faísca",       elementos: ["Elétrico", "Fogo"],   raridade: "Raro",       fontes: ["Reprodução"],
    descricao: "Agitado, solta pequenas descargas quando fica animado." },
  { nome: "Nevasco",      elementos: ["Gelo", "Água"],       raridade: "Muito raro", fontes: ["Reprodução"],
    descricao: "Deixa um rastro de geada por onde voa." },
  { nome: "Ferrugem",     elementos: ["Metal", "Terra"],     raridade: "Muito raro", fontes: ["Reprodução", "Recompensa"],
    descricao: "Coleciona peças de metal antigas para montar o ninho." },
  { nome: "Penumbra",     elementos: ["Trevas", "Vento"],    raridade: "Épico",      fontes: ["Evento"],
    descricao: "Aparece ao anoitecer e voa sem fazer barulho." },
  { nome: "Alvorada",     elementos: ["Luz", "Natureza"],    raridade: "Épico",      fontes: ["Reprodução", "Evento"],
    descricao: "Seu canto anuncia o nascer do sol." },
  { nome: "Estandarte",   elementos: ["Guerra", "Metal"],    raridade: "Épico",      fontes: ["Recompensa"],
    descricao: "Líder nato, está sempre à frente nas batalhas." },
  { nome: "Cristalino",   elementos: ["Puro"],               raridade: "Lendário",   fontes: ["Loja", "Evento"],
    descricao: "Suas escamas refletem a luz como um cristal." },
  { nome: "Crônico",      elementos: ["Tempo", "Magia"],     raridade: "Lendário",   fontes: ["Evento"],
    descricao: "Curioso, vive estudando relógios e ampulhetas." },
  { nome: "Fábula",       elementos: ["Lenda", "Luz"],       raridade: "Lendário",   fontes: ["Reprodução"],
    descricao: "Dizem que conhece todas as histórias dos dragões." },
  { nome: "Devaneio",     elementos: ["Sonho", "Beleza"],    raridade: "Heroico",    fontes: ["Recompensa"],
    descricao: "Visita os sonhos de quem dorme por perto." },
  { nome: "Turbilhão",    elementos: ["Caos", "Vento"],      raridade: "Heroico",    fontes: ["Evento"],
    descricao: "Imprevisível, cria redemoinhos só por diversão." },
  { nome: "Gargalhada",   elementos: ["Felicidade"],         raridade: "Raro",       fontes: ["Mundo Antigo"],
    descricao: "Está sempre de bom humor e anima quem encontra." },
  { nome: "Relicário",    elementos: ["Antigo", "Alma"],     raridade: "Épico",      fontes: ["Mundo Antigo"],
    descricao: "Guardião de segredos esquecidos em ruínas." },
  { nome: "Primordial",   elementos: ["Primal", "Fogo"],     raridade: "Mítico",     fontes: ["Evento", "Recompensa"],
    descricao: "Um dos primeiros dragões, raramente é visto." }
];
