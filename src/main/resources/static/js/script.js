document.addEventListener('DOMContentLoaded', function () {

    // ========================================
    //  Active navigation link
    // ========================================
    var currentPath = window.location.pathname;
    document.querySelectorAll('.nav-links a').forEach(function (link) {
        var href = link.getAttribute('href');
        if (currentPath === href || (href !== '/' && currentPath.startsWith(href))) {
            link.classList.add('active');
        }
    });

    // ========================================
    //  Auto-dismiss alerts after 6 seconds
    // ========================================
    document.querySelectorAll('.pixel-alert').forEach(function (alert) {
        setTimeout(function () {
            alert.style.transition = 'opacity 0.4s ease';
            alert.style.opacity = '0';
            setTimeout(function () {
                alert.remove();
            }, 400);
        }, 6000);
    });

    // ========================================
    //  Confirm before delete
    // ========================================
    document.querySelectorAll('.btn-excluir').forEach(function (btn) {
        btn.addEventListener('click', function (e) {
            e.preventDefault();
            var nome = this.getAttribute('data-nome') || 'este registro';
            if (confirm('Tem certeza que deseja excluir "' + nome + '"?\nEsta ação não pode ser desfeita.')) {
                var form = this.closest('form');
                if (form) {
                    form.submit();
                } else {
                    var url = this.getAttribute('data-url');
                    if (url) {
                        var f = document.createElement('form');
                        f.method = 'post';
                        f.action = url;
                        document.body.appendChild(f);
                        f.submit();
                    }
                }
            }
        });
    });

    // ========================================
    //  Função para exibir Alerta com o R da Equipe Rocket
    // ========================================
    window.mostrarAlertaRocket = function (mensagem) {
        // Remover alerta anterior se houver
        var anterior = document.querySelector('.rocket-toast');
        if (anterior) anterior.remove();

        var toast = document.createElement('div');
        toast.className = 'pixel-alert pixel-alert-rocket rocket-toast';
        toast.innerHTML = 
            '<svg class="rocket-icon" viewBox="0 0 36 36">' +
                '<rect width="36" height="36" rx="4" fill="#181818" stroke="#E52521" stroke-width="2"/>' +
                '<path d="M 8 6 L 22 6 C 26 6 28 8 28 12 C 28 16 26 18 22 18 L 16 18 L 16 20 L 26 30 L 20 30 L 12 21 L 12 30 L 8 30 Z M 13 10 L 13 15 L 20 15 C 22 15 23 14 23 12.5 C 23 11 22 10 20 10 Z" fill="#E52521"/>' +
            '</svg>' +
            '<div class="alert-text">' +
                '<strong>EQUIPE ROCKET ADVERTE:</strong>' +
                '<span>' + mensagem + '</span>' +
            '</div>';

        document.body.appendChild(toast);

        setTimeout(function () {
            toast.style.transition = 'opacity 0.4s ease, transform 0.4s ease';
            toast.style.opacity = '0';
            toast.style.transform = 'translateX(100%)';
            setTimeout(function () { toast.remove(); }, 400);
        }, 5500);
    };

    // ========================================
    //  Validação da Regra de Data (Não permitir data no futuro)
    // ========================================
    var dateInputs = document.querySelectorAll('input[type="date"]');
    var hoje = new Date().toISOString().split('T')[0];

    dateInputs.forEach(function (input) {
        // Define o max para a data de hoje no atributo HTML
        input.setAttribute('max', hoje);

        input.addEventListener('change', function () {
            if (this.value && this.value > hoje) {
                this.value = '';
                mostrarAlertaRocket('A data selecionada é posterior ao dia de hoje! O futuro pertence a outro tempo.');
            } else if (this.id === 'dataAquisicao' && this.value && this.value < '1996-01-01') {
                this.value = '';
                mostrarAlertaRocket('A data de aquisição deve ser a partir de 1996, ano de criação das cartas Pokémon!');
            }
        });
    });

    // ========================================
    //  Bloquear 'e', 'E', '+', '-', '.' em inputs numéricos
    // ========================================
    var numberInputs = document.querySelectorAll('input[type="number"], .only-numbers');
    numberInputs.forEach(function (input) {
        input.addEventListener('keydown', function (e) {
            // Teclas proibidas: 'e', 'E', '+', '-', '.'
            if (['e', 'E', '+', '-', '.'].includes(e.key)) {
                e.preventDefault();
            }
        });

        input.addEventListener('input', function () {
            this.value = this.value.replace(/[^0-9]/g, '');
        });
    });

    // ========================================
    //  Validação de CPF (Somente números e formato)
    // ========================================
    var cpfInput = document.getElementById('cpf');
    if (cpfInput) {
        cpfInput.addEventListener('keydown', function (e) {
            // Permitir teclas de controle (Backspace, Tab, setas, etc.)
            if (e.key === 'Backspace' || e.key === 'Tab' || e.key === 'ArrowLeft' || e.key === 'ArrowRight' || e.key === 'Delete') {
                return;
            }
            // Bloquear qualquer caractere que não seja número
            if (!/^[0-9]$/.test(e.key)) {
                e.preventDefault();
            }
        });

        cpfInput.addEventListener('input', function () {
            var v = this.value.replace(/\D/g, '');
            if (v.length > 11) v = v.substring(0, 11);

            // Máscara 000.000.000-00
            if (v.length > 9) {
                v = v.replace(/(\d{3})(\d{3})(\d{3})(\d{1,2})/, '$1.$2.$3-$4');
            } else if (v.length > 6) {
                v = v.replace(/(\d{3})(\d{3})(\d{1,3})/, '$1.$2.$3');
            } else if (v.length > 3) {
                v = v.replace(/(\d{3})(\d{1,3})/, '$1.$2');
            }
            this.value = v;
        });
    }

    // ========================================
    //  Validação de Senha Forte no Cadastro / Alteração
    // ========================================
    var senhaInput = document.getElementById('senha');
    var formCadastro = document.getElementById('formCadastro');
    if (formCadastro && senhaInput) {
        formCadastro.addEventListener('submit', function (e) {
            var val = senhaInput.value;
            var temMaiuscula = /[A-Z]/.test(val);
            var temMinuscula = /[a-z]/.test(val);
            var temEspecial = /[^a-zA-Z0-9]/.test(val);

            if (val.length < 6 || !temMaiuscula || !temMinuscula || !temEspecial) {
                e.preventDefault();
                mostrarAlertaRocket('A senha deve ter no mínimo 6 caracteres, com pelo menos 1 letra maiúscula, 1 minúscula e 1 caractere especial (!@#$%).');
            }
        });
    }

});
