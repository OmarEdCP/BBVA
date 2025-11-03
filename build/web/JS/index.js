(function(){
  const API_RETIRO = "http://localhost:8080/BBVA/api/cuenta/retiroCuenta";
  const API_SALDO_CAJERO = "http://localhost:8080/BBVA/api/cuenta/getSaldoCajero";

  const form = document.getElementById('withdrawForm');
  const tarjetaInput = document.getElementById('tarjeta');
  const montoInput = document.getElementById('monto');
  const nipInput = document.getElementById('nip');
  const btn = document.getElementById('btnSubmit');
  const btnText = document.getElementById('btnText');
  const spinner = document.getElementById('spinner');
  const resultArea = document.getElementById('resultArea');
  const dineroCajeroDiv = document.getElementById('dineroCajero');

  let saldoCajero = 0;

  // Formatear número de tarjeta
  tarjetaInput.addEventListener('input', (e) => {
    let v = e.target.value.replace(/\D/g,'').slice(0,16);
    let parts = v.match(/.{1,4}/g);
    e.target.value = parts ? parts.join(' ') : v;
  });

  // Formatear monto
  montoInput.addEventListener('input', (e) => {
    let v = e.target.value.replace(/[^\d.]/g,'');
    const parts = v.split('.');
    if(parts.length>2) v = parts[0] + '.' + parts.slice(1).join('');
    if(parts[1]) v = parts[0] + '.' + parts[1].slice(0,2);
    e.target.value = v;
  });

  // Mostrar mensajes
  function showAlert(message, type='success') {
    resultArea.innerHTML = '';
    const div = document.createElement('div');
    div.className = 'alert ' + (type === 'success' ? 'success' : 'error');
    div.textContent = message;
    resultArea.appendChild(div);
  }

  // Estado del botón
  function setLoading(loading) {
    if (loading) {
      btn.setAttribute('disabled','');
      btnText.textContent = 'Procesando…';
      spinner.classList.remove('sr-only');
    } else {
      btn.removeAttribute('disabled');
      btnText.textContent = 'Retirar';
      spinner.classList.add('sr-only');
    }
  }

  // Validaciones
  function validateFields(tarjeta, monto, nip) {
    const cleanTarjeta = tarjeta.replace(/\s/g,'');
    if (cleanTarjeta.length !== 16) return 'El número de tarjeta debe tener 16 dígitos.';
    if (!/^\d+(\.\d{1,2})?$/.test(monto) || Number(monto) <= 0) return 'Ingresa un monto válido mayor a 0.';
    if (!/^\d{4,6}$/.test(nip)) return 'El NIP debe tener 4 a 6 dígitos.';
    if (Number(monto) > saldoCajero) return `El cajero solo tiene $${saldoCajero.toFixed(2)} disponibles.`;
    return null;
  }

  // Formato application/x-www-form-urlencoded
  function encodeFormData(data) {
    return Object.keys(data)
      .map(key => encodeURIComponent(key) + '=' + encodeURIComponent(data[key]))
      .join('&');
  }

async function getSaldoCajero() {
  try {
    const res = await fetch(API_SALDO_CAJERO, { method: 'GET' });
    if (!res.ok) throw new Error('Error al obtener el saldo del cajero');
    
    const data = await res.json();

    if (Array.isArray(data) && data.length > 0) {
      const primerCajero = data[0];
      saldoCajero = parseFloat(primerCajero.monto_disponible || 0);
console.log(saldoCajero);
      // Mostrar saldo y ubicación
      dineroCajeroDiv.innerHTML = `
        $${saldoCajero.toFixed(2)} <br>
        <small style="color:#555;">(${primerCajero.ubicacion})</small>
      `;
    } else {
      dineroCajeroDiv.textContent = 'No hay información de cajeros disponible.';
      saldoCajero = 0;
    }

  } catch (err) {
    console.error(err);
    dineroCajeroDiv.textContent = 'Error al cargar saldo del cajero.';
    saldoCajero = 0;
  }
}

  // Manejar el retiro
  form.addEventListener('submit', async (ev) => {
    ev.preventDefault();
    resultArea.innerHTML = '';

    const tarjeta = tarjetaInput.value.trim();
    const monto = montoInput.value.trim();
    const nip = nipInput.value.trim();

    const clientError = validateFields(tarjeta, monto, nip);
    if (clientError) {
      showAlert(clientError, 'error');
      return;
    }

    setLoading(true);

    try {
      const payload = {
        tarjeta: tarjeta.replace(/\s/g,''),
        monto: monto,
        nip: nip
      };

      const res = await fetch(API_RETIRO, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8'
        },
        body: encodeFormData(payload)
      });

      const text = await res.text();
      let json;
      try { json = JSON.parse(text); } catch(e){ json = { result: text }; }

      if (!res.ok) {
        showAlert(json.result || 'Error del servidor', 'error');
      } else {
        if (json.result && /exitoso/i.test(json.result)) {
          showAlert(json.result, 'success');
          form.reset();
          await getSaldoCajero(); // Actualizar saldo tras retiro
        } else {
          showAlert(json.result || 'Operación no completada', 'error');
        }
      }
    } catch (err) {
      showAlert('Error de conexión con el servidor', 'error');
      console.error(err);
    } finally {
      setLoading(false);
    }
  });
    // Ejecutar carga inicial del saldo del cajero
  getSaldoCajero();
})();
