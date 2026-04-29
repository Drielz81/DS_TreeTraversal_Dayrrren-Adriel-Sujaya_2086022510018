4.3h. ketika setiap node hanya punya maksimal satu child, dan semua child selalu berada di sisi yang sama. 
4.3i. a. Runtime print nama directory: O(n)
        Untuk mencetak nama directory hanya perlu mengunjungi setiap directory node satu kali. Jumlah directory ada n, jadi traversalnya O(n). Tidak peduli seberapa banyak file di dalam setiap directory, program tidak menyentuh file sama sekali, hanya directory nodenya.

        b. Runtime print nama file: O(N + n)
        Untuk mencetak semua file, program harus mengunjungi setiap directory untuk tahu apa isinya tidak ada cara untuk melewati directory dan langsung ke file karena file tersimpan di dalam directory. Jadi program harus traverse semua n directory nodes O(n), ditambah membaca setiap satu dari N files O(N).
        Total: O(N + n).